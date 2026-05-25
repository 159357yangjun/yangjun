package com.example.demo.service;

import com.example.demo.dto.AiAnalysisDTO;
import com.example.demo.vo.AiAnalysisVO;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AiSimulateService {

    private static final Map<String, List<String>> KEYWORD_MAP = Map.of(
            "LEAVE", List.of("请假", "休假", "调休", "病假", "事假"),
            "REPAIR", List.of("维修", "报修", "故障", "损坏", "更换"),
            "FINANCE", List.of("报销", "费用", "预算", "审批", "结算")
    );

    private static final Map<String, String> URGENCY_MAP = Map.of(
            "LEAVE", "MEDIUM",
            "REPAIR", "HIGH",
            "FINANCE", "LOW"
    );

    public AiAnalysisVO generateAnalysis(AiAnalysisDTO dto) {
        AiAnalysisVO vo = new AiAnalysisVO();
        vo.setSummary(generateSummary(dto.getTitle(), dto.getType(), dto.getDescription()));
        vo.setUrgency(determineUrgency(dto.getTitle(), dto.getType()));
        vo.setKeywords(extractKeywords(dto.getTitle(), dto.getType(), dto.getDescription()));
        return vo;
    }

    private String generateSummary(String title, String type, String description) {
        String typeName = switch (type) {
            case "LEAVE" -> "请假";
            case "REPAIR" -> "报修";
            case "FINANCE" -> "财务";
            default -> "通用";
        };
        return String.format("【%s工单】%s。%s", typeName, title,
                description != null && description.length() > 50
                        ? description.substring(0, 50) + "..." : description);
    }

    private String determineUrgency(String title, String type) {
        if (title != null && (title.contains("紧急") || title.contains(" ASAP"))) {
            return "HIGH";
        }
        return URGENCY_MAP.getOrDefault(type, "MEDIUM");
    }

    private List<String> extractKeywords(String title, String type, String description) {
        Set<String> keywords = new LinkedHashSet<>();
        List<String> typeKeywords = KEYWORD_MAP.getOrDefault(type, Collections.emptyList());
        for (String kw : typeKeywords) {
            if ((title != null && title.contains(kw)) || (description != null && description.contains(kw))) {
                keywords.add(kw);
            }
        }
        if (keywords.isEmpty() && !typeKeywords.isEmpty()) {
            keywords.add(typeKeywords.get(0));
        }
        if (title != null) {
            for (char c : title.toCharArray()) {
                if (c >= 0x4e00 && c <= 0x9fff && keywords.size() < 5) {
                    String word = String.valueOf(c);
                    if (!keywords.contains(word)) keywords.add(word);
                }
            }
        }
        return new ArrayList<>(keywords);
    }
}

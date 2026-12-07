package com.dhruv.devdetective.dto;

import java.util.List;

public record FileView(Long id, String path, String kind, List<String> lines) {
}
package com.example.chatgpttutorial.model;

import java.util.List;

public class GenerateContentResponse {
    public List<Candidate> candidates;

    public static class Candidate {
        public Content content;
    }

    public static class Content {
        public String role;
        public List<Part> parts;
    }

    public static class Part {
        public String text;
    }
}
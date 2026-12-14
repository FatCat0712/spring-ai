package com.javatechie.spring_openai_demo.service;

import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.OpenAiAudioSpeechOptions;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

@Service
public class MultiModalityService {

    private final OpenAiAudioTranscriptionModel audioTranscriptionModel;
    private final OpenAiAudioSpeechModel audioSpeechModel;
    private final ImageModel imageModel;

    public MultiModalityService(
            OpenAiAudioTranscriptionModel audioTranscriptionModel,
            OpenAiAudioSpeechModel audioSpeechModel,
            ImageModel imageModel
    ) {
        this.audioTranscriptionModel = audioTranscriptionModel;
        this.audioSpeechModel = audioSpeechModel;
        this.imageModel = imageModel;
    }

    // convert voice/audio/speech to text
    public String convertAudioToText(Resource audioFile) {
        return audioTranscriptionModel.transcribe(audioFile);
    }

    // convert text to voice/audio/speech
    public String convertTextToAudio(String text) throws IOException {
        OpenAiAudioSpeechOptions options = OpenAiAudioSpeechOptions.builder()
                .voice(OpenAiAudioSpeechOptions.Voice.SHIMMER)
                .build();
        byte[] audioContentBytes = audioSpeechModel
                .call(new TextToSpeechPrompt(text, options))
                .getResult()
                .getOutput();
        Path audioPath = Path.of("ai_generated_audio.mp3");

        Files.write(audioPath, audioContentBytes);
        return "Audio generated and saved to: " + audioPath.toAbsolutePath();
    }

    // convert text -> image
    public byte[] generateImageBytes(String text) {
        ImageOptions options = OpenAiImageOptions.builder()
                .quality("high")
                .model("gpt-image-2.6-flare")
//                .style("natural")
                .height(1024)
                .width(1024)
                .user("basant")
//                .responseFormat("url")
                .build();

        ImageResponse response = imageModel.call(
                new ImagePrompt(
                        text,
                        options
                )
        );

        String base64 = response.getResult()
                .getOutput()
                .getB64Json();

        return Base64.getDecoder().decode(base64);
    }
}

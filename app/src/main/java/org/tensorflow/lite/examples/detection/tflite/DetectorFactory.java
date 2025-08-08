package org.tensorflow.lite.examples.detection.tflite;

import android.content.res.AssetManager;

import java.io.IOException;

public class DetectorFactory {
    public static YoloV5Classifier getDetector(
            final AssetManager assetManager,
            final String modelFilename)
            throws IOException {
        String labelFilename = "file:///android_asset/label.txt";
        boolean isQuantized = true;
        int inputSize = 0;

        if (modelFilename.equals("Yolov8n.tflite")) {
            inputSize = 416;
        }
        return YoloV5Classifier.create(assetManager, modelFilename, labelFilename, isQuantized,
                inputSize);


    }

}

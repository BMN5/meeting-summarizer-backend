import sys
import os
import warnings
from faster_whisper import WhisperModel

def main():
    try:
        if len(sys.argv) < 2:
            return

        audio_path = sys.argv[1]

        # Suppress ctranslate2 logs
        os.environ["CT2_VERBOSE"] = "0"
        os.environ["CT2_LOG_LEVEL"] = "ERROR"

        warnings.filterwarnings("ignore")

        model = WhisperModel("base", device="cpu")

        segments, info = model.transcribe(audio_path)
        transcript = " ".join([segment.text.strip() for segment in segments])

        print(transcript.strip())

    except Exception as e:
        print("ERROR:", str(e))

if __name__ == "__main__":
    main()

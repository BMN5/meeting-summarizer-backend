# summarize.py
import sys
from transformers import pipeline

def main():
    try:
        if len(sys.argv) < 2:
            print("Usage: python summarize.py <transcript_file_path>")
            return

        transcript_file = sys.argv[1]

        # Read transcript
        with open(transcript_file, "r", encoding="utf-8") as f:
            transcript = f.read()

        # Use smaller/faster summarization model
        summarizer = pipeline(
            "summarization",
            model="sshleifer/distilbart-cnn-6-6",  # smaller than 12-6
            device=-1  # -1 for CPU, 0 for GPU
        )

        # Generate summary with fewer tokens to speed up
        summary = summarizer(transcript, max_length=100, min_length=30, do_sample=False)

        print(summary[0]['summary_text'])

    except Exception as e:
        print("ERROR:", str(e))

if __name__ == "__main__":
    main()

import cv2
import mediapipe as mp
from flask import Flask, jsonify
import base64

app = Flask(__name__)

mp_hands = mp.solutions.hands
hands = mp_hands.Hands()
cap = cv2.VideoCapture(0)

@app.route('/frame')
def get_frame():
    success, frame = cap.read()
    if not success:
        return jsonify({"points": [], "image": ""})

    frame = cv2.flip(frame, 1)

    h, w, _ = frame.shape

    frame_rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
    result = hands.process(frame_rgb)

    points = []

    if result.multi_hand_landmarks:
        for hand_landmarks in result.multi_hand_landmarks:
            for lm in hand_landmarks.landmark:
                points.append({
                    "x": int(lm.x * w),
                    "y": int(lm.y * h)
                })

    _, buffer = cv2.imencode('.jpg', frame)
    jpg_as_text = base64.b64encode(buffer).decode('utf-8')

    return jsonify({"points": points, "image": jpg_as_text})

app.run(port=5000)

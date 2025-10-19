package com.annpurna.bazaar;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private TextView textQuestionNumber, textQuestion, textScore;
    private RadioGroup choicesGroup;
    private RadioButton choiceA, choiceB, choiceC, choiceD;
    private AppCompatButton btnNext, btnTryAgain, btnShareScore;
    private View quizCard, scoreCard;

    // Example quiz data
    private String[][] questions = {
            {"What is the capital of France?", "Paris", "Rome", "Madrid", "Berlin", "A"},
            {"Who wrote 'Hamlet'?", "Shakespeare", "Tolstoy", "Hemingway", "Dickens", "A"},
            {"The boiling point of water is?", "90°C", "100°C", "120°C", "80°C", "B"},
            {"What is H2O?", "Salt", "Water", "Sugar", "Oxygen", "B"},
            {"Largest planet in solar system?", "Earth", "Mars", "Jupiter", "Venus", "C"},
            {"Which is a programming language?", "HTML", "CSS", "Python", "HTTP", "C"},
            {"Fastest land animal?", "Lion", "Cheetah", "Horse", "Tiger", "B"},
            {"Currency of Japan?", "Dollar", "Yen", "Euro", "Won", "B"},
            {"Square root of 81?", "9", "8", "7", "6", "A"},
            {"What color is the sun?", "Yellow", "Blue", "Red", "Green", "A"},
            {"Which ocean is the largest?", "Atlantic", "Indian", "Arctic", "Pacific", "D"},
            {"Who painted the Mona Lisa?", "Van Gogh", "Da Vinci", "Picasso", "Rembrandt", "B"},
            {"What is the smallest prime number?", "1", "2", "3", "5", "B"},
            {"Which country is known as the Land of the Rising Sun?", "China", "Japan", "Thailand", "India", "B"},
            {"Which is the longest river in the world?", "Amazon", "Yangtze", "Nile", "Mississippi", "C"},
            {"What is the freezing point of water?", "0°C", "32°C", "100°C", "−10°C", "A"},
            {"Who discovered gravity?", "Newton", "Einstein", "Galileo", "Tesla", "A"},
            {"Which planet is closest to the Sun?", "Earth", "Venus", "Mars", "Mercury", "D"},
            {"Which element has the chemical symbol 'O'?", "Gold", "Oxygen", "Osmium", "Ozone", "B"},
            {"What is the main language of Brazil?", "Spanish", "Portuguese", "French", "English", "B"},
            {"Which animal is known as the King of the Jungle?", "Tiger", "Elephant", "Lion", "Bear", "C"},
            {"Who invented the telephone?", "Edison", "Bell", "Tesla", "Morse", "B"},
            {"How many continents are there?", "5", "6", "7", "8", "C"},
            {"What is the hardest natural substance?", "Iron", "Diamond", "Gold", "Platinum", "B"},
            {"Which organ pumps blood?", "Liver", "Brain", "Heart", "Lung", "C"},
            {"What is the largest mammal?", "Elephant", "Whale", "Hippo", "Rhino", "B"},
            {"Who is known as the Father of Computers?", "Newton", "Babbage", "Turing", "Pascal", "B"},
            {"Which gas do plants absorb?", "Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen", "B"},
            {"Which country hosts the Eiffel Tower?", "Italy", "Spain", "France", "Germany", "C"},
            {"How many legs does a spider have?", "6", "8", "10", "12", "B"},
            {"What is the capital of India?", "Mumbai", "Delhi", "Kolkata", "Chennai", "B"},
            {"Which is the largest desert?", "Kalahari", "Sahara", "Gobi", "Arctic", "B"},
            {"Who wrote 'Romeo and Juliet'?", "Shakespeare", "Dickens", "Hugo", "Twain", "A"},
            {"Which planet is known as the Red Planet?", "Jupiter", "Mars", "Earth", "Venus", "B"},
            {"What is the tallest animal?", "Giraffe", "Elephant", "Tiger", "Horse", "A"},
            {"Which festival is known as the Festival of Lights?", "Christmas", "Diwali", "Eid", "Hanukkah", "B"},
            {"What is 5 × 6?", "11", "30", "56", "65", "B"},
            {"Which country is famous for pyramids?", "Mexico", "Egypt", "Greece", "Peru", "B"},
            {"Which is not a primary color?", "Red", "Blue", "Green", "Yellow", "C"},
            {"Which is the largest organ in the human body?", "Heart", "Liver", "Skin", "Brain", "C"},
            {"Who is the author of 'Harry Potter'?", "Rowling", "Tolkien", "Lewis", "King", "A"},
            {"What is the capital of Italy?", "Madrid", "Rome", "Berlin", "Paris", "B"},
            {"Which is the fastest bird?", "Eagle", "Falcon", "Parrot", "Ostrich", "B"},
            {"Which planet has rings?", "Mars", "Venus", "Saturn", "Mercury", "C"},
            {"How many sides does a hexagon have?", "5", "6", "7", "8", "B"},
            {"Who invented the airplane?", "Wright Brothers", "Bell", "Edison", "Tesla", "A"},
            {"What is the largest ocean?", "Atlantic", "Indian", "Arctic", "Pacific", "D"},
            {"Which instrument has keys?", "Guitar", "Violin", "Piano", "Drum", "C"},
            {"Where is Mount Everest?", "India", "Nepal", "China", "Bhutan", "B"},
            {"Which is the national sport of Canada?", "Cricket", "Hockey", "Soccer", "Tennis", "B"},
            {"What is the boiling point of water?", "90°C", "100°C", "120°C", "80°C", "B"},
            {"Which blood group is universal donor?", "A", "B", "O", "AB", "C"},
            {"Which country hosted the 2016 Summer Olympics?", "China", "Brazil", "UK", "Russia", "B"},
            {"What is the largest land animal?", "Elephant", "Giraffe", "Bear", "Rhino", "A"},
            {"Which is the smallest continent?", "Europe", "Australia", "Antarctica", "Africa", "B"},
            {"Who painted 'Starry Night'?", "Picasso", "Van Gogh", "Da Vinci", "Monet", "B"},
            {"What is the process by which plants make food?", "Respiration", "Photosynthesis", "Digestion", "Transpiration", "B"}
    };

    private int currentQuestion = 0;
    private int score = 0;
    private String[] userAnswers = new String[10];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textQuestionNumber = findViewById(R.id.textQuestionNumber);
        textQuestion = findViewById(R.id.textQuestion);
        choicesGroup = findViewById(R.id.choicesGroup);
        choiceA = findViewById(R.id.choiceA);
        choiceB = findViewById(R.id.choiceB);
        choiceC = findViewById(R.id.choiceC);
        choiceD = findViewById(R.id.choiceD);
        btnNext = findViewById(R.id.btnNext);
        quizCard = findViewById(R.id.quizCard);

        scoreCard = findViewById(R.id.scoreCard);
        textScore = findViewById(R.id.textScore);
        btnTryAgain = findViewById(R.id.btnTryAgain);
        btnShareScore = findViewById(R.id.btnShareScore);

        loadQuestion();

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int checkedId = choicesGroup.getCheckedRadioButtonId();
                if (checkedId == -1) {
                    Toast.makeText(MainActivity.this, "Please select an answer.", Toast.LENGTH_SHORT).show();
                    return;
                }
                String answer = "";
                if (checkedId == R.id.choiceA) answer = "A";
                else if (checkedId == R.id.choiceB) answer = "B";
                else if (checkedId == R.id.choiceC) answer = "C";
                else if (checkedId == R.id.choiceD) answer = "D";
                userAnswers[currentQuestion] = answer;
                if (answer.equals(questions[currentQuestion][5])) score++;
                currentQuestion++;
                if (currentQuestion < questions.length) {
                    loadQuestion();
                } else {
                    showScore();
                    saveScoreToLocal();
                }
            }
        });

        btnTryAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentQuestion = 0;
                score = 0;
                userAnswers = new String[10];
                scoreCard.setVisibility(View.GONE);
                quizCard.setVisibility(View.VISIBLE);
                loadQuestion();
            }
        });

        btnShareScore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String shareText = "I scored " + score + "/10 on QuizTen! Can you beat my score?";
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, shareText);
                startActivity(Intent.createChooser(intent, "Share your score via"));
            }
        });
    }

    private void loadQuestion() {
        textQuestionNumber.setText("Question " + (currentQuestion + 1) + "/10");
        textQuestion.setText(questions[currentQuestion][0]);
        choiceA.setText("A. " + questions[currentQuestion][1]);
        choiceB.setText("B. " + questions[currentQuestion][2]);
        choiceC.setText("C. " + questions[currentQuestion][3]);
        choiceD.setText("D. " + questions[currentQuestion][4]);
        choicesGroup.clearCheck();
    }

    private void showScore() {
        quizCard.setVisibility(View.GONE);
        scoreCard.setVisibility(View.VISIBLE);
        textScore.setText("Your Score: " + score + "/10");
    }

    private void saveScoreToLocal() {
        SharedPreferences prefs = getSharedPreferences("QuizTenScores", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("lastScore", score);
        editor.apply();
    }
}
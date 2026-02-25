function scoreToGradePoint(score){
  score = Number(score);

  if (score >= 70) return 5;
  if (score >= 60) return 4;
  if (score >= 50) return 3;
  if (score >= 45) return 2;
  return 0;
};

function calcCGPA(coursesArray){
  if (coursesArray.length === 0){
    return null;
  }
  let totalWeightedPoints = 0;
  let totalUnits = 0;
  for (const course of coursesArray){
    const gradePoint = scoreToGradePoint(course.score);

    totalWeightedPoints += gradePoint * Number(course.unit);
    totalUnits += Number(course.unit);
  }
  return totalWeightedPoints / totalUnits;
}
// const p = document.createElement("p");
// p.textContent = "I love JavaScript";
// document.body.appendChild(p);
const btn = document.getElementById("addCourse");
const calcButton = document.getElementById("calcCGPA");

const courseCodeInput = document.getElementById("course-code");
const courseUnitInput = document.getElementById("units");
const courseScoreInput = document.getElementById("score");

const cgpaResult = document.getElementById("cgpaResult");
const courseList = document.getElementById("courseList");
const output = document.querySelector("output[name='score-display']");
const form = document.querySelector("form");
const courses = [];

btn.addEventListener("click", function(event){
  event.preventDefault();
  console.log("Add course clicked!");
  const course = {
  code: courseCodeInput.value,
  unit: courseUnitInput.value,
  score: courseScoreInput.value,
  };
  courses.push(course);
  console.log(courses);
  const courseUI = document.createElement("li");
  courseUI.textContent = course.code + " | " + course.unit + " | " + course.score;
  courseList.appendChild(courseUI);
});

courseScoreInput.addEventListener("input", function(){
  output.value = parseInt(courseScoreInput.value);
});

calcButton.addEventListener("click", function(event){
  event.preventDefault();
  const cgpa = calcCGPA(courses);

  if (cgpa === null){
    cgpaResult.textContent = courses.length === 0 ? "Add at least one course first." : "Invalid score found; please fix inputs.";
    return;
  }

  cgpaResult.textContent = "CGPA: " + cgpa.toFixed(2);
});
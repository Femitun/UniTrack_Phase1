public class Student{
  private String name;
  private String matricNo;
  private double cgpa;

  public String getName(){
    return name;
  }

  public void setCgpa(double score){
    if (score >= 0 && score <= 5){
      this.cgpa = score;
    } 
    else{
      System.out.println("Invalid score! Please enter a valid score.");
    }
  }

  public Student(String name, String matricNo){
    this.name = name;
    this.matricNo = matricNo; 
  }
  public static void main(String[] args){
  Student MyObj = new Student("Femi", "22kfkgkgdjg");
  MyObj.setCgpa(4.8);
  System.out.println("Name: " + MyObj.getName() + "\nMatric No: " + MyObj.matricNo);
  }
}




// The Data: Define three private variables: name (String), matricNo (String), and cgpa (double).
// The Constructor: Write a public constructor that takes name and matricNo as inputs and saves them into your private variables. (Hint: Use this.name = name).

// The Gatekeepers: Write a public method called getName() that returns the name. Write another called setCgpa(double score) that only updates the CGPA if the score is between 0.0 and 5.0.
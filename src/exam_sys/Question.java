package exam_sys;

public class Question {
	private int qid;
	private String qText;
	private String opt1;
	private String opt2;
	private String opt3;
	private String opt4;
	private int correctOpt;
	
	public Question(int qid, String qText, String opt1, String opt2, String opt3, String opt4, int correctOpt) {
		super();
		this.qid = qid;
		this.qText = qText;
		this.opt1 = opt1;
		this.opt2 = opt2;
		this.opt3 = opt3;
		this.opt4 = opt4;
		this.correctOpt = correctOpt;
	}

	public int getQid() { return qid; }
	public String getqText() { return qText; }
	public String getOpt1() { return opt1; }
	public String getOpt2() { return opt2; }
	public String getOpt3() { return opt3; }
	public String getOpt4() { return opt4; }
	public int getCorrectOpt() { return correctOpt; }
}
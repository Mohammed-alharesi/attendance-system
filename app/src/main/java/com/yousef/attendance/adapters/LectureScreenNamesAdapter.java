package com.yousef.attendance.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yousef.attendance.R;
import com.yousef.attendance.models.StudentModel;

import java.util.List;

public class LectureScreenNamesAdapter extends RecyclerView.Adapter<LectureScreenNamesViewHolder> {

    private Context context;
    private List<StudentModel.data> names;

    public LectureScreenNamesAdapter(Context context, List<StudentModel.data> names) {
        this.context = context;
        this.names = names;
    }

    @NonNull
    @Override
    public LectureScreenNamesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.lecture_screen_students_names_model, parent, false);
        return new LectureScreenNamesViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LectureScreenNamesViewHolder holder1, int position) {

        StudentModel.data name = names.get(position);

        int color;
        if (name.getStudent().getStudent_semester().equals("1") || name.getStudent().getStudent_semester().equals("2")){
            color = R.color.lvlOne;
        }else if (name.getStudent().getStudent_semester().equals("3") || name.getStudent().getStudent_semester().equals("4")){
            color = R.color.lvlTwo;
        }else if (name.getStudent().getStudent_semester().equals("5") || name.getStudent().getStudent_semester().equals("6")){
            color = R.color.lvlThree;
        }else {
            color = R.color.lvlFour;
        }

        holder1.studentNumber.setText(String.valueOf(position + 1));
        holder1.studentNumber.setTextColor(context.getResources().getColor(color, null));
        holder1.studentName.setText(name.getStudent().getStudent_name());
        holder1.studentName.setTextColor(context.getResources().getColor(color, null));
        holder1.modelBg.setBackgroundColor(
                position % 2 == 0 ?
                        context.getResources().getColor(R.color.namesGrayBg, null) :
                        context.getResources().getColor(R.color.white, null)
        );
        holder1.first.setBackgroundColor(context.getResources().getColor(color, null));
        holder1.second.setBackgroundColor(context.getResources().getColor(color, null));
        holder1.present.setChecked(true);
    }

    @Override
    public int getItemCount() {
        return names.size();
    }

}

class LectureScreenNamesViewHolder extends RecyclerView.ViewHolder {

    LinearLayout modelBg;
    TextView studentNumber;
    TextView studentName;
    View first, second;
    RadioButton present, absent;

    public LectureScreenNamesViewHolder(@NonNull View itemView) {
        super(itemView);

        modelBg = itemView.findViewById(R.id.lecture_screen_students_names_model);
        studentNumber = itemView.findViewById(R.id.lecture_screen_students_names_model_number);
        studentName = itemView.findViewById(R.id.lecture_screen_students_names_model_name);
        first = itemView.findViewById(R.id.lecture_screen_students_names_model_view1);
        second = itemView.findViewById(R.id.lecture_screen_students_names_model_view2);
        present = itemView.findViewById(R.id.lecture_screen_students_names_model_present_radio);
        absent = itemView.findViewById(R.id.lecture_screen_students_names_model_absent_radio);

    }
}
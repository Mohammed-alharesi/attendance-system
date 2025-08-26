package com.yousef.attendance.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.yousef.attendance.R;
import com.yousef.attendance.activities.home.LectureActivity;
import com.yousef.attendance.models.SavedReportsModel;
import com.yousef.attendance.utils.LocaleManager;

import java.util.List;

public class SavedReportsAdapter extends RecyclerView.Adapter<SavedReportsViewHolder> {

    private Context context;
    private List<SavedReportsModel> reports;
    private static final int REQUEST_CONNECT = 100;

    public SavedReportsAdapter(Context context, List<SavedReportsModel> reports) {
        this.context = context;
        this.reports = reports;
    }

    @NonNull
    @Override
    public SavedReportsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.main_reports_model, parent, false);
        return new SavedReportsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SavedReportsViewHolder holder1, int position) {

        final SavedReportsViewHolder holder = holder1;
        SavedReportsModel report = reports.get(position);

//        Glide.with(context).load(lecture.getMediumURL()).into(holder.itemImg);
        switch (report.getLvl()) {
            case 1:
                holder.levelImg.setImageResource(R.drawable.one);
                break;
            case 2:
                holder.levelImg.setImageResource(R.drawable.two);
                break;
            case 3:
                holder.levelImg.setImageResource(R.drawable.three);
                break;
            case 4:
                holder.levelImg.setImageResource(R.drawable.four);
                break;
        }

        holder.dayOfReport.setText(report.getDay());
        holder.majorName.setText(report.getSection());
        holder.subjectName.setText(report.getSubject());
        holder.dateOfReport.setText(report.getDate());

        holder.staticsBtn.setOnClickListener(v -> {
            //TODO: Jump to Statistics Screen.
        });
        holder.printBtn.setOnClickListener(v -> {
            //TODO: Jump to printers Screen.


//                Check if the Bluetooth is available and on.
//                if (!Tools.isBlueToothOn(context)) return;
//
//
//                PrefMng.saveActivePrinter(context, PrefMng.PRN_WOOSIM_SELECTED);
//
//                //Pick a Bluetooth device
//            Activity origin = (Activity)context;
//                Intent i = new Intent(context, DeviceListActivity.class);
////                origin.startActivityForResult(i, REQUEST_CONNECT);
//                startActivityForResult(origin, i, REQUEST_CONNECT,null);
        });
        holder.viewReportBtn.setOnClickListener(v -> {
            //TODO: Jump to report Screen.
            context.startActivity(new Intent(context, LectureActivity.class));
        });
        holder.uploadBtn.setOnClickListener(v -> {
            //TODO: Show uploading dialog.
            LocaleManager.sync(context);
        });


    }

    @Override
    public int getItemCount() {
        return reports.size();
    }

}

class SavedReportsViewHolder extends RecyclerView.ViewHolder {

    ImageView levelImg;
    TextView dayOfReport;
    TextView majorName;
    TextView subjectName;
    TextView dateOfReport;
    CardView reportView;
    ImageButton staticsBtn, printBtn, viewReportBtn, uploadBtn;

    public SavedReportsViewHolder(@NonNull View itemView) {
        super(itemView);

        levelImg = itemView.findViewById(R.id.main_reports_model_lvl_img);
        dayOfReport = itemView.findViewById(R.id.main_reports_model_day_txt);
        majorName = itemView.findViewById(R.id.main_reports_model_major_txt);
        subjectName = itemView.findViewById(R.id.main_reports_model_subject_txt);
        dateOfReport = itemView.findViewById(R.id.main_reports_model_date_txt);
        reportView = itemView.findViewById(R.id.report_view);
        staticsBtn = itemView.findViewById(R.id.logout_btn);
        printBtn = itemView.findViewById(R.id.main_reports_model_print_btn);
        viewReportBtn = itemView.findViewById(R.id.main_reports_model_view_btn);
        uploadBtn = itemView.findViewById(R.id.main_reports_model_upload_btn);

    }
}
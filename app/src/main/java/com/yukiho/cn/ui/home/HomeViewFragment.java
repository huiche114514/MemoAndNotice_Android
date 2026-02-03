package com.yukiho.cn.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.yukiho.cn.R;
import com.yukiho.cn.Utils.SendNotice;

public class HomeViewFragment extends Fragment {
    private boolean NotificationShown = false;
    private EditText ContentEditText;
    private EditText TitleEditText;
    private Button SendNoticeButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_homeview, container, false);

        ContentEditText = rootView.findViewById(R.id.Content_EditText);
        TitleEditText = rootView.findViewById(R.id.Title_EditText);
        SendNoticeButton = rootView.findViewById(R.id.Send_Notice_Button);

        updateButtonText();
        return rootView;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SendNoticeButton.setOnClickListener(v -> {

            String title = TitleEditText.getText().toString();
            String content = ContentEditText.getText().toString();

            if (!NotificationShown) {
                if (!content.isEmpty() && !title.isEmpty()) {
                    SendNotice.sendNotification(requireContext(), title, content);
                    NotificationShown = true;
                } else {
                    Toast.makeText(requireContext(), R.string.java_no_content, Toast.LENGTH_LONG).show();
                }
            } else {
                SendNotice.cancelAllNotification(requireContext());
                NotificationShown = false;
            }
            updateButtonText();
        });
    }

    private void updateButtonText() {
        if (NotificationShown) {
            SendNoticeButton.setText(R.string.hide_text);
        } else {
            SendNoticeButton.setText(R.string.send_text);
        }
    }
}

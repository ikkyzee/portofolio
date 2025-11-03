package com.rofi.fodiinaja.profile; // Pastikan package-nya benar

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.app.AlertDialog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.rofi.fodiinaja.R;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileFragment extends Fragment {

    private ImageButton btnKembali;
    private CircleImageView imgProfile;
    private TextView tvUsername, tvEmail;
    // Deklarasikan tombol-tombol opsi
    private TextView btnEditProfil, btnGantiPassword, btnPusatBantuan;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Inisialisasi semua komponen dari layout
        btnKembali = view.findViewById(R.id.btn_kembali_profil);
        imgProfile = view.findViewById(R.id.img_profile_picture);
        tvUsername = view.findViewById(R.id.tv_profile_username);
        tvEmail = view.findViewById(R.id.tv_profile_email);
        btnEditProfil = view.findViewById(R.id.btn_edit_profil);
        btnGantiPassword = view.findViewById(R.id.btn_ganti_password);
        btnPusatBantuan = view.findViewById(R.id.btn_pusat_bantuan);

        // Memuat data pengguna yang sedang login
        loadUserData();

        // Fungsi untuk tombol kembali
        btnKembali.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        // --- FUNGSI UNTUK TOMBOL EDIT PROFIL ---
        btnEditProfil.setOnClickListener(v -> {
            // Membuat Intent untuk pindah ke EditProfileActivity
            Intent intent = new Intent(getActivity(), EditProfileActivity.class);
            startActivity(intent);
        });

        // --- FUNGSI UNTUK TOMBOL GANTI PASSWORD ---
        btnGantiPassword.setOnClickListener(v -> {
            // Membuat Intent untuk pindah ke ChangePasswordActivity
            Intent intent = new Intent(getActivity(), ChangePasswordActivity.class);
            startActivity(intent);
        });

        // --- FUNGSI UNTUK TOMBOL PUSAT BANTUAN ---
        btnPusatBantuan.setOnClickListener(v -> {
            // Menampilkan dialog konfirmasi untuk menghubungi via WhatsApp
            new AlertDialog.Builder(getContext())
                    .setTitle("Pusat Bantuan")
                    .setMessage("Untuk bantuan lebih lanjut, silakan hubungi kami melalui WhatsApp.")
                    .setPositiveButton("Hubungi", (dialog, which) -> {
                        // Buka WhatsApp ke nomor tertentu (ganti dengan nomor Anda)
                        String url = "https://api.whatsapp.com/send?phone=6285179933021";
                        Intent i = new Intent(Intent.ACTION_VIEW);
                        i.setData(Uri.parse(url));
                        startActivity(i);
                    })
                    .setNegativeButton("Tutup", null)
                    .show();
        });

        return view;
    }

    private void loadUserData() {
        // Mengambil username dari SharedPreferences
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("CURRENT_USERNAME", "Pengguna Tamu");

        tvUsername.setText(username);
        tvEmail.setText(username + "@foodinaja.com"); // Contoh email
    }

    @Override
    public void onResume() {
        super.onResume();
        // Muat ulang data setiap kali fragment ini ditampilkan kembali.
        // Ini penting agar jika ada perubahan di halaman "Edit Profil",
        // data di halaman ini akan langsung ter-update.
        loadUserData();
    }
}

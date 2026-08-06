package com.example.diachi;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MainActivity extends AppCompatActivity {

    MapView map;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().load(
                getApplicationContext(),
                getSharedPreferences("osm", MODE_PRIVATE)
        );

        setContentView(R.layout.activity_main);

        // Ánh xạ map
        map = findViewById(R.id.map);

        map.setMultiTouchControls(true);

        // Tọa độ nhà trọ
        GeoPoint nhaTro =
                new GeoPoint(21.066378, 105.772812);

        // Zoom
        map.getController().setZoom(18.0);

        map.getController().setCenter(nhaTro);

        Marker marker = new Marker(map);

        marker.setPosition(nhaTro);

        marker.setTitle("Nhà trọ của tôi");

        map.getOverlays().add(marker);
    }
}
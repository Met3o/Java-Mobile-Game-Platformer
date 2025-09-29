package uk.ac.reading.vojha.drawingPane;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;


public class MainActivity extends AppCompatActivity {

    private DrawingView paintView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // SET /ADD activity_main here

        // ADD paintView resources in a variable called  view resources
        paintView = findViewById(R.id.paintView);

        //Display matrix
        DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        paintView.init(metrics); // calling paint view method init - which starts the paint preview */
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.main, menu); // CHANGE HERE
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch(item.getItemId()) {
            case R.id.normal:
                paintView.normal();
                return true;
            case R.id.emboss:
                paintView.emboss();
                return true;
            case R.id.blur:
                paintView.blur();
                return true;
            case R.id.clear:
                paintView.clear();
                return true;
                //ADD CODE FOR CASE FOR BRUSH STROKE WIDTH CHANGE
            case R.id.thiner_brush:
                paintView.brushSize();
                return true;

                //ADD CODE CASE FOR COLOR CHANGE
                // your code
            case R.id.color:
                paintView.color();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }
}

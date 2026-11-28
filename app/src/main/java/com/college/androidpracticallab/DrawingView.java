package com.college.androidpracticallab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class DrawingView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public DrawingView(Context context, AttributeSet attributes) {
        super(context, attributes);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();

        paint.setColor(Color.BLUE);
        paint.setStrokeWidth(5);
        canvas.drawLine(24, 35, width - 24, 35, paint);

        paint.setColor(Color.rgb(40, 145, 90));
        canvas.drawCircle(width / 2, 105, 42, paint);

        paint.setColor(Color.rgb(230, 145, 30));
        canvas.drawRect(35, 175, width - 35, 245, paint);

        paint.setColor(Color.DKGRAY);
        paint.setTextSize(20);
        canvas.drawText("Line, circle, rectangle and text", 20, 280, paint);
    }
}

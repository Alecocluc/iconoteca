package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartPieSlice: ImageVector
    get() {
        if (_ChartPieSlice != null) {
            return _ChartPieSlice!!
        }
        _ChartPieSlice = ImageVector.Builder(
            name = "ChartPieSlice",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(102f, 109.5f)
                verticalLineToRelative(-72f)
                arcToRelative(6f, 6f, 0f, false, false, -8f, -5.66f)
                arcTo(102f, 102f, 0f, false, false, 27.7f, 146.59f)
                arcToRelative(6f, 6f, 0f, false, false, 8.9f, 4.11f)
                lineToRelative(62.4f, -36f)
                arcTo(6f, 6f, 0f, false, false, 102f, 109.5f)
                close()
                moveTo(90f, 106f)
                lineToRelative(-51.66f, 29.8f)
                quadTo(38f, 131.91f, 38f, 128f)
                arcTo(90.1f, 90.1f, 0f, false, true, 90f, 46.42f)
                close()
                moveTo(216.57f, 77.45f)
                curveToRelative(-0.08f, -0.16f, -0.16f, -0.32f, -0.25f, -0.47f)
                arcToRelative(3f, 3f, 0f, false, false, -0.27f, -0.42f)
                arcTo(102f, 102f, 0f, false, false, 128f, 26f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(93f)
                lineTo(42.2f, 171.46f)
                arcToRelative(6f, 6f, 0f, false, false, -2.15f, 8.22f)
                arcTo(102f, 102f, 0f, false, false, 230f, 128f)
                arcTo(101.41f, 101.41f, 0f, false, false, 216.57f, 77.45f)
                close()
                moveTo(134f, 38.2f)
                arcToRelative(90f, 90f, 0f, false, true, 68.76f, 39.74f)
                lineTo(134f, 118f)
                close()
                moveTo(128f, 218f)
                arcToRelative(90.48f, 90.48f, 0f, false, true, -74.38f, -39.31f)
                lineToRelative(77.31f, -45f)
                lineToRelative(0.17f, -0.1f)
                lineToRelative(77.67f, -45.24f)
                arcTo(90f, 90f, 0f, false, true, 128f, 218f)
                close()
            }
        }.build()
        return _ChartPieSlice!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPieSlice: ImageVector? = null

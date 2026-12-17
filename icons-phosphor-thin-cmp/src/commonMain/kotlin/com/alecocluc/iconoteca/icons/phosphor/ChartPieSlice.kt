package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartPieSlice: ImageVector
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
                moveTo(100f, 109.5f)
                verticalLineToRelative(-72f)
                arcToRelative(4f, 4f, 0f, false, false, -5.33f, -3.77f)
                arcToRelative(100f, 100f, 0f, false, false, -65f, 112.5f)
                arcTo(4f, 4f, 0f, false, false, 35.6f, 149f)
                lineTo(98f, 113f)
                arcTo(4f, 4f, 0f, false, false, 100f, 109.5f)
                close()
                moveToRelative(-8f, -2.31f)
                lineTo(36.67f, 139.11f)
                arcTo(92f, 92f, 0f, false, true, 92f, 43.34f)
                close()
                moveTo(214.79f, 78.36f)
                curveToRelative(-0.06f, -0.13f, -0.12f, -0.25f, -0.19f, -0.37f)
                reflectiveCurveToRelative(-0.15f, -0.23f, -0.22f, -0.34f)
                arcTo(100.07f, 100.07f, 0f, false, false, 128f, 28f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(94.12f)
                lineTo(43.2f, 173.18f)
                arcToRelative(4f, 4f, 0f, false, false, -1.43f, 5.49f)
                arcTo(100f, 100f, 0f, false, false, 228f, 128f)
                arcTo(99.42f, 99.42f, 0f, false, false, 214.79f, 78.36f)
                close()
                moveTo(132f, 36.09f)
                arcTo(92.05f, 92.05f, 0f, false, true, 205.59f, 78.6f)
                lineTo(132f, 121.46f)
                close()
                moveTo(128f, 220f)
                arcToRelative(92.47f, 92.47f, 0f, false, true, -77.22f, -42f)
                lineTo(130f, 131.91f)
                lineToRelative(0.1f, -0.06f)
                lineTo(209.6f, 85.53f)
                arcTo(92f, 92f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _ChartPieSlice!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPieSlice: ImageVector? = null

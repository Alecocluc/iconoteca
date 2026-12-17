package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartPieSlice: ImageVector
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
                moveTo(93.82f, 116.64f)
                arcTo(12f, 12f, 0f, false, false, 100f, 106.15f)
                verticalLineTo(40.74f)
                arcTo(12f, 12f, 0f, false, false, 83f, 29.83f)
                arcTo(108.26f, 108.26f, 0f, false, false, 20f, 128f)
                curveToRelative(0f, 3.37f, 0.16f, 6.76f, 0.47f, 10.1f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, 9.38f)
                close()
                moveTo(76f, 62.06f)
                verticalLineToRelative(37f)
                lineTo(44.81f, 116.36f)
                arcTo(84.39f, 84.39f, 0f, false, true, 76f, 62.06f)
                close()
                moveToRelative(145.88f, 12.6f)
                curveToRelative(-0.11f, -0.24f, -0.24f, -0.47f, -0.37f, -0.7f)
                reflectiveCurveToRelative(-0.26f, -0.43f, -0.4f, -0.63f)
                arcTo(108.05f, 108.05f, 0f, false, false, 128f, 20f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(89.53f)
                lineTo(39.18f, 166.27f)
                arcToRelative(12f, 12f, 0f, false, false, -4.3f, 16.46f)
                arcTo(108f, 108f, 0f, false, false, 236f, 128f)
                arcTo(107.22f, 107.22f, 0f, false, false, 221.88f, 74.66f)
                close()
                moveTo(140f, 44.85f)
                arcToRelative(84.08f, 84.08f, 0f, false, true, 54f, 31.24f)
                lineToRelative(-54f, 31.46f)
                close()
                moveTo(128f, 212f)
                arcToRelative(84.47f, 84.47f, 0f, false, true, -65.57f, -31.5f)
                lineToRelative(71.42f, -41.6f)
                lineToRelative(0.36f, -0.2f)
                lineTo(206f, 96.87f)
                arcTo(84f, 84f, 0f, false, true, 128f, 212f)
                close()
            }
        }.build()
        return _ChartPieSlice!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPieSlice: ImageVector? = null

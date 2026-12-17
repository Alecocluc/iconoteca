package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Strategy: ImageVector
    get() {
        if (_Strategy != null) {
            return _Strategy!!
        }
        _Strategy = ImageVector.Builder(
            name = "Strategy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 188f)
                arcToRelative(36f, 36f, 0f, true, true, -36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 104f, 188f)
                close()
                moveTo(34.34f, 117.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineTo(60f, 103.31f)
                lineToRelative(14.34f, 14.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(71.31f, 92f)
                lineTo(85.66f, 77.66f)
                arcTo(8f, 8f, 0f, false, false, 74.34f, 66.34f)
                lineTo(60f, 80.69f)
                lineTo(45.66f, 66.34f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 77.66f)
                lineTo(48.69f, 92f)
                lineTo(34.34f, 106.34f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 117.66f)
                close()
                moveToRelative(173f, 70.34f)
                lineToRelative(14.35f, -14.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(196f, 176.69f)
                lineToRelative(-14.34f, -14.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(184.69f, 188f)
                lineToRelative(-14.35f, 14.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(196f, 199.31f)
                lineToRelative(14.34f, 14.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(157.66f, 50.34f)
                lineTo(155.31f, 48f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(59.31f)
                lineToRelative(2.34f, 2.35f)
                curveToRelative(17.93f, 17.93f, 17.9f, 35.4f, 14.71f, 46.9f)
                curveToRelative(-4.64f, 16.77f, -19.36f, 31.77f, -35f, 35.68f)
                arcTo(8f, 8f, 0f, false, false, 128f, 160f)
                arcToRelative(8.13f, 8.13f, 0f, false, false, 2f, -0.24f)
                curveToRelative(21.21f, -5.3f, 40.35f, -24.6f, 46.53f, -46.93f)
                curveTo(182.58f, 90.78f, 175.9f, 68.59f, 157.66f, 50.34f)
                close()
            }
        }.build()
        return _Strategy!!
    }

@Suppress("ObjectPropertyName")
private var _Strategy: ImageVector? = null

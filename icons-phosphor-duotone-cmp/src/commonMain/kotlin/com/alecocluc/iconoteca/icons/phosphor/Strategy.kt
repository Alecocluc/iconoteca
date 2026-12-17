package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Strategy: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 188f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 96f, 188f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 152f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 68f, 152f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 68f, 208f)
                close()
                moveTo(34.34f, 106.34f)
                lineTo(48.69f, 92f)
                lineTo(34.34f, 77.66f)
                arcTo(8f, 8f, 0f, false, true, 45.66f, 66.34f)
                lineTo(60f, 80.69f)
                lineTo(74.34f, 66.34f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 77.66f)
                lineTo(71.31f, 92f)
                lineToRelative(14.35f, 14.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(60f, 103.31f)
                lineTo(45.66f, 117.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                close()
                moveToRelative(187.32f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(196f, 199.31f)
                lineToRelative(-14.34f, 14.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(184.69f, 188f)
                lineToRelative(-14.35f, -14.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(196f, 176.69f)
                lineToRelative(14.34f, -14.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(207.31f, 188f)
                close()
                moveToRelative(-45.19f, -89.51f)
                curveToRelative(-6.18f, 22.33f, -25.32f, 41.63f, -46.53f, 46.93f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, -2f, 0.24f)
                arcToRelative(8f, 8f, 0f, false, true, -1.93f, -15.76f)
                curveToRelative(15.63f, -3.91f, 30.35f, -18.91f, 35f, -35.68f)
                curveToRelative(3.19f, -11.5f, 3.22f, -29f, -14.71f, -46.9f)
                lineTo(144f, 59.31f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(155.31f)
                lineToRelative(2.35f, 2.34f)
                curveTo(175.9f, 68.59f, 182.58f, 90.78f, 176.47f, 112.83f)
                close()
            }
        }.build()
        return _Strategy!!
    }

@Suppress("ObjectPropertyName")
private var _Strategy: ImageVector? = null

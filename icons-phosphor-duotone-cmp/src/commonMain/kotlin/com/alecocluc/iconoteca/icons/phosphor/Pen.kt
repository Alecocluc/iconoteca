package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pen: ImageVector
    get() {
        if (_Pen != null) {
            return _Pen!!
        }
        _Pen = ImageVector.Builder(
            name = "Pen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(221.66f, 90.34f)
                lineTo(192f, 120f)
                lineTo(136f, 64f)
                lineToRelative(29.66f, -29.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 0f)
                lineTo(221.66f, 79f)
                arcTo(8f, 8f, 0f, false, true, 221.66f, 90.34f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.32f, 73.37f)
                lineTo(182.63f, 28.69f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineTo(36.69f, 152f)
                arcTo(15.86f, 15.86f, 0f, false, false, 32f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(92.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 104f, 219.31f)
                lineToRelative(83.67f, -83.66f)
                lineToRelative(3.48f, 13.9f)
                lineToRelative(-36.8f, 36.79f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 11.32f)
                lineToRelative(40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, 2.11f, -7.6f)
                lineToRelative(-6.9f, -27.61f)
                lineTo(227.32f, 96f)
                arcTo(16f, 16f, 0f, false, false, 227.32f, 73.37f)
                close()
                moveTo(48f, 208f)
                verticalLineTo(179.31f)
                lineTo(76.69f, 208f)
                close()
                moveToRelative(48f, -3.31f)
                lineTo(51.31f, 160f)
                lineTo(136f, 75.31f)
                lineTo(180.69f, 120f)
                close()
                moveToRelative(96f, -96f)
                lineTo(147.32f, 64f)
                lineToRelative(24f, -24f)
                lineTo(216f, 84.69f)
                close()
            }
        }.build()
        return _Pen!!
    }

@Suppress("ObjectPropertyName")
private var _Pen: ImageVector? = null

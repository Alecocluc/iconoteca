package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Dress: ImageVector
    get() {
        if (_Dress != null) {
            return _Dress!!
        }
        _Dress = ImageVector.Builder(
            name = "Dress",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211f, 211.27f)
                lineToRelative(-0.06f, -0.12f)
                lineToRelative(-46.41f, -98.86f)
                lineToRelative(21.68f, -34f)
                lineToRelative(0f, -0.1f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 0f, -12.34f)
                lineToRelative(-0.15f, -0.24f)
                lineTo(164f, 34f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(33.82f)
                lineToRelative(-6.13f, 7.67f)
                arcToRelative(28f, 28f, 0f, false, true, -43.74f, 0f)
                lineTo(100f, 33.82f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(34f)
                lineTo(69.86f, 65.59f)
                lineToRelative(-0.15f, 0.24f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 0f, 12.34f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, 0.05f, 0.1f)
                lineToRelative(21.68f, 34f)
                lineTo(45f, 211.15f)
                lineToRelative(-0.06f, 0.12f)
                arcTo(12f, 12f, 0f, false, false, 56f, 228f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 11f, -16.73f)
                close()
                moveTo(76.54f, 74f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -4f)
                lineTo(96.21f, 41.9f)
                lineToRelative(3.68f, 4.59f)
                arcToRelative(36f, 36f, 0f, false, false, 56.22f, 0f)
                lineToRelative(3.68f, -4.59f)
                lineTo(179.49f, 70f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 4f)
                lineToRelative(-21.65f, 34f)
                horizontalLineTo(98.19f)
                close()
                moveTo(203.33f, 218.2f)
                arcTo(3.94f, 3.94f, 0f, false, true, 200f, 220f)
                horizontalLineTo(56f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -3.33f, -1.8f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, -0.36f, -3.72f)
                lineTo(98.54f, 116f)
                horizontalLineToRelative(58.92f)
                lineToRelative(46.23f, 98.48f)
                arcTo(3.89f, 3.89f, 0f, false, true, 203.33f, 218.2f)
                close()
            }
        }.build()
        return _Dress!!
    }

@Suppress("ObjectPropertyName")
private var _Dress: ImageVector? = null

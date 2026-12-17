package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Asterisk: ImageVector
    get() {
        if (_Asterisk != null) {
            return _Asterisk!!
        }
        _Asterisk = ImageVector.Builder(
            name = "Asterisk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 128f)
                arcToRelative(72f, 72f, 0f, true, true, -72f, -72f)
                arcTo(72f, 72f, 0f, false, true, 200f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.86f, 180.12f)
                arcToRelative(8f, 8f, 0f, false, true, -11f, 2.74f)
                lineTo(136f, 142.13f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(142.13f)
                lineTo(52.12f, 182.86f)
                arcToRelative(8f, 8f, 0f, true, true, -8.23f, -13.72f)
                lineTo(112.45f, 128f)
                lineTo(43.89f, 86.86f)
                arcToRelative(8f, 8f, 0f, true, true, 8.23f, -13.72f)
                lineTo(120f, 113.87f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(73.87f)
                lineToRelative(67.88f, -40.73f)
                arcToRelative(8f, 8f, 0f, true, true, 8.23f, 13.72f)
                lineTo(143.55f, 128f)
                lineToRelative(68.56f, 41.14f)
                arcTo(8f, 8f, 0f, false, true, 214.86f, 180.12f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null

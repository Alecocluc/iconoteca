package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Tipi: ImageVector
    get() {
        if (_Tipi != null) {
            return _Tipi!!
        }
        _Tipi = ImageVector.Builder(
            name = "Tipi",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184.32f, 216f)
                horizontalLineTo(71.68f)
                lineTo(128f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.74f, 211.69f)
                lineTo(137.5f, 53.5f)
                lineToRelative(21.24f, -33.19f)
                arcToRelative(8f, 8f, 0f, false, false, -13.48f, -8.62f)
                lineTo(128f, 38.66f)
                lineToRelative(-17.26f, -27f)
                arcToRelative(8f, 8f, 0f, true, false, -13.48f, 8.62f)
                lineTo(118.5f, 53.5f)
                lineTo(17.26f, 211.69f)
                arcTo(8f, 8f, 0f, false, false, 24f, 224f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 6.74f, -12.31f)
                close()
                moveTo(86.3f, 208f)
                lineTo(128f, 142.84f)
                lineTo(169.7f, 208f)
                close()
                moveToRelative(102.4f, 0f)
                lineToRelative(-54f, -84.31f)
                arcToRelative(8f, 8f, 0f, false, false, -13.48f, 0f)
                lineTo(67.3f, 208f)
                horizontalLineTo(38.62f)
                lineTo(128f, 68.34f)
                lineTo(217.38f, 208f)
                close()
            }
        }.build()
        return _Tipi!!
    }

@Suppress("ObjectPropertyName")
private var _Tipi: ImageVector? = null

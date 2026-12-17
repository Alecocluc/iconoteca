package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextAUnderline: ImageVector
    get() {
        if (_TextAUnderline != null) {
            return _TextAUnderline!!
        }
        _TextAUnderline = ImageVector.Builder(
            name = "TextAUnderline",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(173.18f, 128f)
                horizontalLineTo(82.82f)
                lineTo(128f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60.59f, 175.24f)
                arcToRelative(8f, 8f, 0f, false, false, 10.65f, -3.83f)
                lineTo(87.9f, 136f)
                horizontalLineToRelative(80.2f)
                lineToRelative(16.66f, 35.41f)
                arcToRelative(8f, 8f, 0f, true, false, 14.48f, -6.82f)
                lineToRelative(-64f, -136f)
                arcToRelative(8f, 8f, 0f, false, false, -14.48f, 0f)
                lineToRelative(-64f, 136f)
                arcTo(8f, 8f, 0f, false, false, 60.59f, 175.24f)
                close()
                moveTo(128f, 50.79f)
                lineTo(160.57f, 120f)
                horizontalLineTo(95.43f)
                close()
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
            }
        }.build()
        return _TextAUnderline!!
    }

@Suppress("ObjectPropertyName")
private var _TextAUnderline: ImageVector? = null

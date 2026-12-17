package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TelevisionSimple: ImageVector
    get() {
        if (_TelevisionSimple != null) {
            return _TelevisionSimple!!
        }
        _TelevisionSimple = ImageVector.Builder(
            name = "TelevisionSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 80f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 40f, 64f)
                horizontalLineToRelative(68.69f)
                lineTo(74.34f, 29.66f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 18.34f)
                lineTo(128f, 60.69f)
                lineToRelative(42.34f, -42.35f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, 11.32f)
                lineTo(147.31f, 64f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 80f)
                close()
            }
        }.build()
        return _TelevisionSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TelevisionSimple: ImageVector? = null

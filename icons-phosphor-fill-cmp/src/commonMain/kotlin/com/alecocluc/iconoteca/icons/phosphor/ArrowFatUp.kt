package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowFatUp: ImageVector
    get() {
        if (_ArrowFatUp != null) {
            return _ArrowFatUp!!
        }
        _ArrowFatUp = ImageVector.Builder(
            name = "ArrowFatUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.39f, 123.06f)
                arcTo(8f, 8f, 0f, false, true, 224f, 128f)
                horizontalLineTo(184f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(128f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(96f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(96f, 96f)
                arcTo(8f, 8f, 0f, false, true, 231.39f, 123.06f)
                close()
            }
        }.build()
        return _ArrowFatUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatUp: ImageVector? = null

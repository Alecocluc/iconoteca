package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowFatRight: ImageVector
    get() {
        if (_ArrowFatRight != null) {
            return _ArrowFatRight!!
        }
        _ArrowFatRight = ImageVector.Builder(
            name = "ArrowFatRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 133.66f)
                lineToRelative(-96f, 96f)
                arcTo(8f, 8f, 0f, false, true, 128f, 224f)
                verticalLineTo(184f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, true, 48f, 72f)
                horizontalLineToRelative(80f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(96f, 96f)
                arcTo(8f, 8f, 0f, false, true, 237.66f, 133.66f)
                close()
            }
        }.build()
        return _ArrowFatRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatRight: ImageVector? = null

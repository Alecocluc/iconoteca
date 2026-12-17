package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowFatLineRight: ImageVector
    get() {
        if (_ArrowFatLineRight != null) {
            return _ArrowFatLineRight!!
        }
        _ArrowFatLineRight = ImageVector.Builder(
            name = "ArrowFatLineRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(189.66f, 42.34f)
                lineToRelative(-96f, -96f)
                arcTo(8f, 8f, 0f, false, false, 128f, 32f)
                verticalLineTo(72f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(96f, -96f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 122.34f)
                close()
            }
        }.build()
        return _ArrowFatLineRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLineRight: ImageVector? = null

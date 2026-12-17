package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowCircleDownLeft: ImageVector
    get() {
        if (_ArrowCircleDownLeft != null) {
            return _ArrowCircleDownLeft!!
        }
        _ArrowCircleDownLeft = ImageVector.Builder(
            name = "ArrowCircleDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(164.24f, 91.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineTo(110.49f, 154f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(33.51f)
                lineToRelative(53.76f, -53.75f)
                arcTo(6f, 6f, 0f, false, true, 164.24f, 91.76f)
                close()
            }
        }.build()
        return _ArrowCircleDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownLeft: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowElbowLeft: ImageVector
    get() {
        if (_ArrowElbowLeft != null) {
            return _ArrowElbowLeft!!
        }
        _ArrowElbowLeft = ImageVector.Builder(
            name = "ArrowElbowLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.83f, 98.83f)
                lineToRelative(-96f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(28f, 89.66f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(33.66f)
                lineTo(136f, 186.34f)
                lineToRelative(93.17f, -93.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _ArrowElbowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeft: ImageVector? = null

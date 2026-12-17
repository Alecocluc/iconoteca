package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowRightUp: ImageVector
    get() {
        if (_ArrowElbowRightUp != null) {
            return _ArrowElbowRightUp!!
        }
        _ArrowElbowRightUp = ImageVector.Builder(
            name = "ArrowElbowRightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.24f, 100.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(182f, 62.49f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(170f)
                verticalLineTo(62.49f)
                lineToRelative(-37.76f, 37.75f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(48f, 48f)
                arcTo(6f, 6f, 0f, false, true, 228.24f, 100.24f)
                close()
            }
        }.build()
        return _ArrowElbowRightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRightUp: ImageVector? = null

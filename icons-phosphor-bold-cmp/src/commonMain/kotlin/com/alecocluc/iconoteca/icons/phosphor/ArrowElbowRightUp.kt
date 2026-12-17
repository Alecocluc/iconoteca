package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowRightUp: ImageVector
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
                moveTo(232.49f, 104.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(188f, 77f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(164f)
                verticalLineTo(77f)
                lineToRelative(-27.51f, 27.52f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 232.49f, 104.49f)
                close()
            }
        }.build()
        return _ArrowElbowRightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRightUp: ImageVector? = null

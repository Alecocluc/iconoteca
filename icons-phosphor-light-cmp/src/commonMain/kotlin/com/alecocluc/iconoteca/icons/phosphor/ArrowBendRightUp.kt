package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowBendRightUp: ImageVector
    get() {
        if (_ArrowBendRightUp != null) {
            return _ArrowBendRightUp!!
        }
        _ArrowBendRightUp = ImageVector.Builder(
            name = "ArrowBendRightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.24f, 84.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(158f, 46.49f)
                verticalLineTo(128f)
                arcTo(102.12f, 102.12f, 0f, false, true, 56f, 230f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(90.1f, 90.1f, 0f, false, false, 90f, -90f)
                verticalLineTo(46.49f)
                lineTo(108.24f, 84.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(48f, 48f)
                arcTo(6f, 6f, 0f, false, true, 204.24f, 84.24f)
                close()
            }
        }.build()
        return _ArrowBendRightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightUp: ImageVector? = null

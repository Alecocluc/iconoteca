package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowBendLeftUp: ImageVector
    get() {
        if (_ArrowBendLeftUp != null) {
            return _ArrowBendLeftUp!!
        }
        _ArrowBendLeftUp = ImageVector.Builder(
            name = "ArrowBendLeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 224f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                arcTo(102.12f, 102.12f, 0f, false, true, 98f, 128f)
                verticalLineTo(46.49f)
                lineTo(60.24f, 84.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(110f, 46.49f)
                verticalLineTo(128f)
                arcToRelative(90.1f, 90.1f, 0f, false, false, 90f, 90f)
                arcTo(6f, 6f, 0f, false, true, 206f, 224f)
                close()
            }
        }.build()
        return _ArrowBendLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftUp: ImageVector? = null

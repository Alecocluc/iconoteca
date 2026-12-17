package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendRightUp: ImageVector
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
                moveTo(208.49f, 88.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(164f, 61f)
                verticalLineToRelative(67f)
                arcTo(108.12f, 108.12f, 0f, false, true, 56f, 236f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, -84f)
                verticalLineTo(61f)
                lineTo(112.49f, 88.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 208.49f, 88.49f)
                close()
            }
        }.build()
        return _ArrowBendRightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightUp: ImageVector? = null

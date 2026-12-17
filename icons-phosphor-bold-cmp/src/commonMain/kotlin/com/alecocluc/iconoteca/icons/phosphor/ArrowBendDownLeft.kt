package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendDownLeft: ImageVector
    get() {
        if (_ArrowBendDownLeft != null) {
            return _ArrowBendDownLeft!!
        }
        _ArrowBendDownLeft = ImageVector.Builder(
            name = "ArrowBendDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 56f)
                arcTo(108.12f, 108.12f, 0f, false, true, 128f, 164f)
                horizontalLineTo(61f)
                lineToRelative(27.52f, 27.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(61f, 140f)
                horizontalLineToRelative(67f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, -84f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowBendDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownLeft: ImageVector? = null

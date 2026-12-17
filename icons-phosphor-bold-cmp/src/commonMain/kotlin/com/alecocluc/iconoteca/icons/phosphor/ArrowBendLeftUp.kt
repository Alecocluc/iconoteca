package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendLeftUp: ImageVector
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
                moveTo(212f, 224f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                arcTo(108.12f, 108.12f, 0f, false, true, 92f, 128f)
                verticalLineTo(61f)
                lineTo(64.49f, 88.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(116f, 61f)
                verticalLineToRelative(67f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, 84f)
                arcTo(12f, 12f, 0f, false, true, 212f, 224f)
                close()
            }
        }.build()
        return _ArrowBendLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftUp: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowBendLeftDown: ImageVector
    get() {
        if (_ArrowBendLeftDown != null) {
            return _ArrowBendLeftDown!!
        }
        _ArrowBendLeftDown = ImageVector.Builder(
            name = "ArrowBendLeftDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                verticalLineToRelative(76.69f)
                lineToRelative(34.34f, -34.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(96f, 204.69f)
                verticalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, true, 200f, 24f)
                arcTo(8f, 8f, 0f, false, true, 208f, 32f)
                close()
            }
        }.build()
        return _ArrowBendLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftDown: ImageVector? = null

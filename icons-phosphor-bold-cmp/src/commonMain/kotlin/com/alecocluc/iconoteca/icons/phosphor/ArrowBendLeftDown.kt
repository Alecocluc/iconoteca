package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendLeftDown: ImageVector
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
                moveTo(212f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, 84f)
                verticalLineToRelative(67f)
                lineToRelative(27.51f, -27.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(92f, 195f)
                verticalLineTo(128f)
                arcTo(108.12f, 108.12f, 0f, false, true, 200f, 20f)
                arcTo(12f, 12f, 0f, false, true, 212f, 32f)
                close()
            }
        }.build()
        return _ArrowBendLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftDown: ImageVector? = null

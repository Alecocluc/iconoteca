package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowBendLeftDown: ImageVector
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
                moveTo(204f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, -92f, 92f)
                verticalLineToRelative(86.34f)
                lineToRelative(41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(100f, 214.34f)
                verticalLineTo(128f)
                arcTo(100.11f, 100.11f, 0f, false, true, 200f, 28f)
                arcTo(4f, 4f, 0f, false, true, 204f, 32f)
                close()
            }
        }.build()
        return _ArrowBendLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftDown: ImageVector? = null

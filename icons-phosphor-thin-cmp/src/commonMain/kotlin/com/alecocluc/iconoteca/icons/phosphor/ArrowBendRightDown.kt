package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowBendRightDown: ImageVector
    get() {
        if (_ArrowBendRightDown != null) {
            return _ArrowBendRightDown!!
        }
        _ArrowBendRightDown = ImageVector.Builder(
            name = "ArrowBendRightDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202.83f, 178.83f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(148f, 214.34f)
                verticalLineTo(128f)
                arcTo(92.1f, 92.1f, 0f, false, false, 56f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcTo(100.11f, 100.11f, 0f, false, true, 156f, 128f)
                verticalLineToRelative(86.34f)
                lineToRelative(41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _ArrowBendRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightDown: ImageVector? = null

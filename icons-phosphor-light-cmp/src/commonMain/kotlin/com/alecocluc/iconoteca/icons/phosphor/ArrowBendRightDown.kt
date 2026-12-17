package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowBendRightDown: ImageVector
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
                moveTo(204.24f, 180.24f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(146f, 209.51f)
                verticalLineTo(128f)
                arcTo(90.1f, 90.1f, 0f, false, false, 56f, 38f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcTo(102.12f, 102.12f, 0f, false, true, 158f, 128f)
                verticalLineToRelative(81.51f)
                lineToRelative(37.76f, -37.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _ArrowBendRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightDown: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendRightDown: ImageVector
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
                moveTo(208.49f, 184.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(140f, 195f)
                verticalLineTo(128f)
                arcTo(84.09f, 84.09f, 0f, false, false, 56f, 44f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcTo(108.12f, 108.12f, 0f, false, true, 164f, 128f)
                verticalLineToRelative(67f)
                lineToRelative(27.51f, -27.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _ArrowBendRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightDown: ImageVector? = null

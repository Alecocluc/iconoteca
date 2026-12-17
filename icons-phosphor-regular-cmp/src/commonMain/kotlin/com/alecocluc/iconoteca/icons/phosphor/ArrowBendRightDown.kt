package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowBendRightDown: ImageVector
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
                moveTo(205.66f, 181.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(144f, 204.69f)
                verticalLineTo(128f)
                arcTo(88.1f, 88.1f, 0f, false, false, 56f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcTo(104.11f, 104.11f, 0f, false, true, 160f, 128f)
                verticalLineToRelative(76.69f)
                lineToRelative(34.34f, -34.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
            }
        }.build()
        return _ArrowBendRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightDown: ImageVector? = null

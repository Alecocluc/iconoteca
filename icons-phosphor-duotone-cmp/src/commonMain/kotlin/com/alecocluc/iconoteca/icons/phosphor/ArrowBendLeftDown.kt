package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendLeftDown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 176f)
                lineToRelative(-48f, 48f)
                lineTo(56f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, false, 96f, 128f)
                verticalLineToRelative(40f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 152f, 168f)
                horizontalLineTo(112f)
                verticalLineTo(128f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, -88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(104f, 212.69f)
                lineTo(75.31f, 184f)
                horizontalLineToRelative(57.38f)
                close()
            }
        }.build()
        return _ArrowBendLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftDown: ImageVector? = null

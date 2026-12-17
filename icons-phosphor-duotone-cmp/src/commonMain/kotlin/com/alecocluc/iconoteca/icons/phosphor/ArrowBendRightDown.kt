package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendRightDown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 176f)
                lineToRelative(-48f, 48f)
                lineToRelative(-48f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207.39f, 172.94f)
                arcTo(8f, 8f, 0f, false, false, 200f, 168f)
                horizontalLineTo(160f)
                verticalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 56f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, 88f)
                verticalLineToRelative(40f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 207.39f, 172.94f)
                close()
                moveTo(152f, 212.69f)
                lineTo(123.31f, 184f)
                horizontalLineToRelative(57.38f)
                close()
            }
        }.build()
        return _ArrowBendRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightDown: ImageVector? = null

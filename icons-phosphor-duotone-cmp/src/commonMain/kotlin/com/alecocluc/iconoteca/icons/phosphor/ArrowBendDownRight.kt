package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendDownRight: ImageVector
    get() {
        if (_ArrowBendDownRight != null) {
            return _ArrowBendDownRight!!
        }
        _ArrowBendDownRight = ImageVector.Builder(
            name = "ArrowBendDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 152f)
                lineToRelative(-48f, 48f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 146.34f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 168f, 104f)
                verticalLineToRelative(40f)
                horizontalLineTo(128f)
                arcTo(88.1f, 88.1f, 0f, false, true, 40f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 160f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 146.34f)
                close()
                moveTo(184f, 180.69f)
                verticalLineTo(123.31f)
                lineTo(212.69f, 152f)
                close()
            }
        }.build()
        return _ArrowBendDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownRight: ImageVector? = null

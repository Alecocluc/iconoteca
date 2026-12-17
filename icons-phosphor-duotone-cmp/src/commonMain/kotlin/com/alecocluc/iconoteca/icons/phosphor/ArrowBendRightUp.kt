package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendRightUp: ImageVector
    get() {
        if (_ArrowBendRightUp != null) {
            return _ArrowBendRightUp!!
        }
        _ArrowBendRightUp = ImageVector.Builder(
            name = "ArrowBendRightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 80f)
                horizontalLineTo(104f)
                lineToRelative(48f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205.66f, 74.34f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 104f, 88f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, -88f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcTo(104.11f, 104.11f, 0f, false, false, 160f, 128f)
                verticalLineTo(88f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(123.31f, 72f)
                lineTo(152f, 43.31f)
                lineTo(180.69f, 72f)
                close()
            }
        }.build()
        return _ArrowBendRightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightUp: ImageVector? = null

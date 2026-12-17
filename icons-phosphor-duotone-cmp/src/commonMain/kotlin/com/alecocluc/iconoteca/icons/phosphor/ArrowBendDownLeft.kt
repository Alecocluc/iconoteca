package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendDownLeft: ImageVector
    get() {
        if (_ArrowBendDownLeft != null) {
            return _ArrowBendDownLeft!!
        }
        _ArrowBendDownLeft = ImageVector.Builder(
            name = "ArrowBendDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 104f)
                verticalLineToRelative(96f)
                lineTo(32f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, -88f, 88f)
                horizontalLineTo(88f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 88f, 200f)
                verticalLineTo(160f)
                horizontalLineToRelative(40f)
                arcTo(104.11f, 104.11f, 0f, false, false, 232f, 56f)
                arcTo(8f, 8f, 0f, false, false, 224f, 48f)
                close()
                moveTo(72f, 180.69f)
                lineTo(43.31f, 152f)
                lineTo(72f, 123.31f)
                close()
            }
        }.build()
        return _ArrowBendDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownLeft: ImageVector? = null

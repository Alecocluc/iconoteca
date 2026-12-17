package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendUpLeft: ImageVector
    get() {
        if (_ArrowBendUpLeft != null) {
            return _ArrowBendUpLeft!!
        }
        _ArrowBendUpLeft = ImageVector.Builder(
            name = "ArrowBendUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 56f)
                verticalLineToRelative(96f)
                lineTo(32f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 96f)
                horizontalLineTo(88f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 88f, 152f)
                verticalLineTo(112f)
                horizontalLineToRelative(40f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 96f)
                close()
                moveTo(72f, 132.69f)
                lineTo(43.31f, 104f)
                lineTo(72f, 75.31f)
                close()
            }
        }.build()
        return _ArrowBendUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpLeft: ImageVector? = null

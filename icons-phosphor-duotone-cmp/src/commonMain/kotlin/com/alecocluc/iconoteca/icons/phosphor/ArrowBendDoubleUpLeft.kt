package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendDoubleUpLeft: ImageVector
    get() {
        if (_ArrowBendDoubleUpLeft != null) {
            return _ArrowBendDoubleUpLeft!!
        }
        _ArrowBendDoubleUpLeft = ImageVector.Builder(
            name = "ArrowBendDoubleUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 56f)
                verticalLineToRelative(96f)
                lineTo(80f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(85.66f, 146.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 61.66f)
                lineTo(43.31f, 104f)
                close()
                moveTo(232f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(88.11f, 88.11f, 0f, false, false, -80f, -87.63f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 136f, 56f)
                verticalLineTo(96.3f)
                arcTo(104.15f, 104.15f, 0f, false, true, 232f, 200f)
                close()
                moveTo(120f, 75.31f)
                lineTo(91.31f, 104f)
                lineTo(120f, 132.69f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpLeft: ImageVector? = null

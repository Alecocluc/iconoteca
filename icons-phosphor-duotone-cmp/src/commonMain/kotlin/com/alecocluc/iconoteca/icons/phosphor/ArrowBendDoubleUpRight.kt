package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendDoubleUpRight: ImageVector
    get() {
        if (_ArrowBendDoubleUpRight != null) {
            return _ArrowBendDoubleUpRight!!
        }
        _ArrowBendDoubleUpRight = ImageVector.Builder(
            name = "ArrowBendDoubleUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 104f)
                lineToRelative(-48f, 48f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 109.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(212.69f, 104f)
                lineTo(170.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 109.66f)
                close()
                moveToRelative(-48f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 120f, 152f)
                verticalLineTo(112.37f)
                arcTo(88.11f, 88.11f, 0f, false, false, 40f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcTo(104.15f, 104.15f, 0f, false, true, 120f, 96.3f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 181.66f, 109.66f)
                close()
                moveToRelative(-17f, -5.66f)
                lineTo(136f, 75.31f)
                verticalLineToRelative(57.38f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpRight: ImageVector? = null

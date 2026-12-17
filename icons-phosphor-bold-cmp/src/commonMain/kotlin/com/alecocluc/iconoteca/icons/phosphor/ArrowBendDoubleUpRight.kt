package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendDoubleUpRight: ImageVector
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
            ) {
                moveTo(232.49f, 112.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(207f, 104f)
                lineTo(167.51f, 64.48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 232.49f, 112.49f)
                close()
                moveToRelative(-56f, -17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineTo(139f, 92f)
                horizontalLineTo(128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 20f, 200f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, 84f, -84f)
                horizontalLineToRelative(11f)
                lineToRelative(-27.52f, 27.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(48f, -48f)
                arcTo(12f, 12f, 0f, false, false, 176.49f, 95.51f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpRight: ImageVector? = null

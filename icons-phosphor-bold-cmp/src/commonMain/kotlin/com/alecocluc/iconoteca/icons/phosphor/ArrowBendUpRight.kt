package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendUpRight: ImageVector
    get() {
        if (_ArrowBendUpRight != null) {
            return _ArrowBendUpRight!!
        }
        _ArrowBendUpRight = ImageVector.Builder(
            name = "ArrowBendUpRight",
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
                lineTo(195f, 116f)
                horizontalLineTo(128f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, 84f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcTo(108.12f, 108.12f, 0f, false, true, 128f, 92f)
                horizontalLineToRelative(67f)
                lineTo(167.51f, 64.48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 232.49f, 112.49f)
                close()
            }
        }.build()
        return _ArrowBendUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpRight: ImageVector? = null

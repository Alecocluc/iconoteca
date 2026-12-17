package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Ruler: ImageVector
    get() {
        if (_Ruler != null) {
            return _Ruler!!
        }
        _Ruler = ImageVector.Builder(
            name = "Ruler",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.91f, 74.79f)
                lineTo(181.22f, 22.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(22.09f, 161.41f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.8f)
                lineTo(74.78f, 233.9f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineTo(233.91f, 94.59f)
                arcTo(14f, 14f, 0f, false, false, 233.91f, 74.79f)
                close()
                moveTo(225.42f, 86.1f)
                lineTo(86.1f, 225.41f)
                horizontalLineToRelative(0f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineTo(30.58f, 172.73f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(64f, 136.48f)
                lineToRelative(27.76f, 27.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                lineTo(72.48f, 128f)
                lineTo(96f, 104.48f)
                lineToRelative(27.76f, 27.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(104.48f, 96f)
                lineTo(128f, 72.49f)
                lineToRelative(27.76f, 27.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(136.49f, 64f)
                lineTo(169.9f, 30.59f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(52.69f, 52.68f)
                arcTo(2f, 2f, 0f, false, true, 225.42f, 86.1f)
                close()
            }
        }.build()
        return _Ruler!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler: ImageVector? = null

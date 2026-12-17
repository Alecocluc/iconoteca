package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Plug: ImageVector
    get() {
        if (_Plug != null) {
            return _Plug!!
        }
        _Plug = ImageVector.Builder(
            name = "Plug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 67.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineTo(192f, 103.51f)
                lineTo(152.49f, 64f)
                lineToRelative(35.75f, -35.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(144f, 55.51f)
                lineTo(116.24f, 27.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                lineTo(115.51f, 44f)
                lineTo(61.13f, 98.38f)
                arcToRelative(38f, 38f, 0f, false, false, 0f, 53.75f)
                lineToRelative(17.13f, 17.12f)
                lineToRelative(-50.5f, 50.51f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(50.51f, -50.5f)
                lineToRelative(17.13f, 17.13f)
                arcToRelative(38f, 38f, 0f, false, false, 53.74f, 0f)
                lineTo(212f, 140.49f)
                lineToRelative(7.76f, 7.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(200.49f, 112f)
                lineToRelative(35.75f, -35.76f)
                arcTo(6f, 6f, 0f, false, false, 236.24f, 67.76f)
                close()
                moveTo(149.13f, 186.38f)
                arcToRelative(26f, 26f, 0f, false, true, -36.77f, 0f)
                lineTo(69.62f, 143.64f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, -36.77f)
                lineTo(124f, 52.49f)
                lineTo(203.51f, 132f)
                close()
            }
        }.build()
        return _Plug!!
    }

@Suppress("ObjectPropertyName")
private var _Plug: ImageVector? = null

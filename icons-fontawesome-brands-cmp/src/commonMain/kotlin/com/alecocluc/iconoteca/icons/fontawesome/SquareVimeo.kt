package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareVimeo: ImageVector
    get() {
        if (_SquareVimeo != null) {
            return _SquareVimeo!!
        }
        _SquareVimeo = ImageVector.Builder(
            name = "SquareVimeo",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                close()
                moveTo(318.5f, 309.5f)
                curveToRelative(-43.5f, 56.5f, -80.3f, 84.8f, -110.4f, 84.8f)
                curveToRelative(-18.7f, 0f, -34.4f, -17.2f, -47.3f, -51.6f)
                curveToRelative(-3.8f, -13.9f, -7.3f, -26.9f, -10.5f, -39f)
                curveToRelative(-18.2f, -68.3f, -28.6f, -107.4f, -46.2f, -107.4f)
                curveToRelative(-2.4f, 0f, -10.8f, 5f, -25.1f, 15.1f)
                lineTo(64f, 192f)
                curveToRelative(7f, -6.1f, 13.9f, -12.4f, 20.6f, -18.5f)
                curveToRelative(29.1f, -26.3f, 55.6f, -50.3f, 73.5f, -51.9f)
                curveToRelative(24.9f, -2.4f, 40.2f, 14.6f, 46f, 51.1f)
                curveToRelative(20.5f, 129.6f, 29.6f, 149.2f, 66.8f, 90.5f)
                curveToRelative(13.4f, -21.2f, 20.6f, -37.2f, 21.5f, -48.3f)
                curveToRelative(3.4f, -32.8f, -25.6f, -30.6f, -45.2f, -22.2f)
                curveToRelative(15.7f, -51.5f, 45.8f, -76.5f, 90.1f, -75.1f)
                curveToRelative(32.9f, 1f, 48.4f, 22.4f, 46.5f, 64f)
                curveToRelative(-1.4f, 31.1f, -23.2f, 73.8f, -65.3f, 127.9f)
                close()
            }
        }.build()
        return _SquareVimeo!!
    }

@Suppress("ObjectPropertyName")
private var _SquareVimeo: ImageVector? = null

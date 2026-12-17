package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareXTwitter: ImageVector
    get() {
        if (_SquareXTwitter != null) {
            return _SquareXTwitter!!
        }
        _SquareXTwitter = ImageVector.Builder(
            name = "SquareXTwitter",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveToRelative(297.1f, 84f)
                lineToRelative(-103.8f, 118.6f)
                lineToRelative(122.1f, 161.4f)
                lineToRelative(-95.6f, 0f)
                lineToRelative(-74.8f, -97.9f)
                lineToRelative(-85.7f, 97.9f)
                lineToRelative(-47.5f, 0f)
                lineToRelative(111f, -126.9f)
                lineToRelative(-117.1f, -153.1f)
                lineToRelative(98f, 0f)
                lineToRelative(67.7f, 89.5f)
                lineToRelative(78.2f, -89.5f)
                lineToRelative(47.5f, 0f)
                close()
                moveTo(323.3f, 367.6f)
                lineToRelative(-169.9f, -224.7f)
                lineToRelative(-28.3f, 0f)
                lineToRelative(171.8f, 224.7f)
                lineToRelative(26.4f, 0f)
                close()
            }
        }.build()
        return _SquareXTwitter!!
    }

@Suppress("ObjectPropertyName")
private var _SquareXTwitter: ImageVector? = null

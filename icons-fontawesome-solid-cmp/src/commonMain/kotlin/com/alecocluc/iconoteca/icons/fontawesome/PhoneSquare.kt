package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PhoneSquare: ImageVector
    get() {
        if (_PhoneSquare != null) {
            return _PhoneSquare!!
        }
        _PhoneSquare = ImageVector.Builder(
            name = "PhoneSquare",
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
                moveToRelative(88f, 96.7f)
                curveToRelative(9.8f, -2.7f, 20.1f, 2.4f, 24f, 11.8f)
                lineToRelative(20.3f, 48.7f)
                curveToRelative(3.4f, 8.3f, 1.1f, 17.8f, -5.9f, 23.5f)
                lineToRelative(-22.1f, 18f)
                curveToRelative(16.2f, 35.8f, 44.5f, 65f, 79.6f, 82.4f)
                lineToRelative(19.3f, -23.6f)
                curveToRelative(5.7f, -6.9f, 15.2f, -9.3f, 23.5f, -5.9f)
                lineToRelative(48.7f, 20.3f)
                curveToRelative(9.4f, 3.9f, 14.4f, 14.2f, 11.8f, 24f)
                lineToRelative(-0.8f, 2.8f)
                curveToRelative(-8.8f, 32.3f, -40.1f, 59.9f, -78.2f, 51.8f)
                curveToRelative(-87.5f, -18.5f, -156.3f, -87.4f, -174.9f, -174.9f)
                curveToRelative(-8.1f, -38.1f, 19.5f, -69.4f, 51.8f, -78.2f)
                lineToRelative(2.8f, -0.8f)
                close()
            }
        }.build()
        return _PhoneSquare!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSquare: ImageVector? = null

package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ana: ImageVector
    get() {
        if (_Ana != null) {
            return _Ana!!
        }
        _Ana = ImageVector.Builder(
            name = "Ana",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.11f, 8.975f)
                lineToRelative(-3.454f, 6.05f)
                horizontalLineToRelative(3.432f)
                lineToRelative(3.455f, -6.05f)
                close()
                moveToRelative(3.933f, 0f)
                lineToRelative(-3.455f, 6.05f)
                horizontalLineToRelative(0.959f)
                lineTo(24f, 8.975f)
                close()
                moveToRelative(-10.01f, 0.781f)
                horizontalLineTo(14.8f)
                lineToRelative(0.403f, 5.27f)
                horizontalLineToRelative(-1.31f)
                lineToRelative(-0.025f, -0.58f)
                arcToRelative(0.206f, 0.206f, 0f, false, false, -0.202f, -0.227f)
                horizontalLineToRelative(-1.867f)
                lineToRelative(0.429f, -0.757f)
                horizontalLineToRelative(1.21f)
                curveToRelative(0.151f, 0f, 0.328f, 0.026f, 0.328f, -0.202f)
                lineToRelative(-0.202f, -2.37f)
                curveToRelative(0f, -0.15f, -0.126f, -0.226f, -0.227f, -0.075f)
                lineTo(11.193f, 15f)
                horizontalLineToRelative(-0.882f)
                close()
                moveToRelative(-9.983f, 0f)
                horizontalLineToRelative(1.74f)
                lineToRelative(0.353f, 5.27f)
                horizontalLineToRelative(-1.31f)
                lineToRelative(-0.026f, -0.58f)
                arcToRelative(0.226f, 0.226f, 0f, false, false, -0.227f, -0.227f)
                horizontalLineTo(1.563f)
                lineToRelative(0.429f, -0.757f)
                horizontalLineToRelative(1.386f)
                curveToRelative(0.151f, 0f, 0.328f, 0.026f, 0.328f, -0.202f)
                lineToRelative(-0.151f, -2.37f)
                curveToRelative(0f, -0.15f, -0.126f, -0.226f, -0.227f, -0.075f)
                lineTo(0.882f, 15f)
                horizontalLineTo(0f)
                close()
                moveToRelative(3.278f, 0f)
                horizontalLineToRelative(1.79f)
                lineToRelative(1.16f, 4.084f)
                curveToRelative(0.05f, 0.126f, 0.15f, 0.101f, 0.176f, 0f)
                lineToRelative(0.756f, -4.084f)
                horizontalLineToRelative(0.782f)
                lineToRelative(-0.933f, 5.27f)
                horizontalLineTo(8.244f)
                lineToRelative(-1.135f, -4.034f)
                curveToRelative(-0.025f, -0.101f, -0.151f, -0.127f, -0.176f, 0f)
                lineToRelative(-0.706f, 4.033f)
                horizontalLineToRelative(-0.832f)
                close()
            }
        }.build()
        return _Ana!!
    }

@Suppress("ObjectPropertyName")
private var _Ana: ImageVector? = null

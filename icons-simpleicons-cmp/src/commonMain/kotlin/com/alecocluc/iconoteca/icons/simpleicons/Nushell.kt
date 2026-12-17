package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nushell: ImageVector
    get() {
        if (_Nushell != null) {
            return _Nushell!!
        }
        _Nushell = ImageVector.Builder(
            name = "Nushell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 16.338f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-5.7f)
                curveToRelative(0.417f, -0.624f, 1.205f, -1.309f, 2.127f, -1.309f)
                curveToRelative(1.176f, 0f, 1.34f, 0.64f, 1.34f, 2.247f)
                verticalLineToRelative(4.762f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-5.685f)
                curveToRelative(0f, -1.458f, -0.67f, -2.32f, -2.202f, -2.32f)
                curveToRelative(-0.923f, 0f, -1.964f, 0.46f, -2.59f, 1.264f)
                lineToRelative(-0.103f, -1.1f)
                horizontalLineTo(0f)
                close()
                moveToRelative(10.177f, -7.842f)
                horizontalLineToRelative(-1.25f)
                verticalLineToRelative(5.698f)
                curveToRelative(0f, 1.46f, 0.745f, 2.307f, 2.263f, 2.307f)
                curveToRelative(0.921f, 0f, 1.889f, -0.431f, 2.514f, -1.22f)
                lineToRelative(0.104f, 1.057f)
                horizontalLineToRelative(1.072f)
                verticalLineTo(8.496f)
                horizontalLineToRelative(-1.25f)
                verticalLineToRelative(5.773f)
                curveToRelative(-0.432f, 0.67f, -1.265f, 1.25f, -2.129f, 1.25f)
                curveToRelative(-0.907f, 0f, -1.324f, -0.446f, -1.324f, -1.458f)
                close()
                moveToRelative(8.11f, -0.997f)
                lineToRelative(-0.61f, 0.952f)
                lineToRelative(5.251f, 3.229f)
                lineToRelative(-5.251f, 3.244f)
                lineToRelative(0.669f, 0.922f)
                lineTo(24f, 12.32f)
                verticalLineToRelative(-1.28f)
                close()
            }
        }.build()
        return _Nushell!!
    }

@Suppress("ObjectPropertyName")
private var _Nushell: ImageVector? = null

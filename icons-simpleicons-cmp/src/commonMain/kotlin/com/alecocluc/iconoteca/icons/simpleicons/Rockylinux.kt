package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rockylinux: ImageVector
    get() {
        if (_Rockylinux != null) {
            return _Rockylinux!!
        }
        _Rockylinux = ImageVector.Builder(
            name = "Rockylinux",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.332f, 15.957f)
                curveToRelative(0.433f, -1.239f, 0.668f, -2.57f, 0.668f, -3.957f)
                curveToRelative(0f, -6.627f, -5.373f, -12f, -12f, -12f)
                reflectiveCurveTo(0f, 5.373f, 0f, 12f)
                curveToRelative(0f, 3.28f, 1.315f, 6.251f, 3.447f, 8.417f)
                lineTo(15.62f, 8.245f)
                lineToRelative(3.005f, 3.005f)
                close()
                moveToRelative(-2.192f, 3.819f)
                lineToRelative(-5.52f, -5.52f)
                lineTo(6.975f, 22.9f)
                curveToRelative(1.528f, 0.706f, 3.23f, 1.1f, 5.025f, 1.1f)
                curveToRelative(3.661f, 0f, 6.94f, -1.64f, 9.14f, -4.224f)
                close()
            }
        }.build()
        return _Rockylinux!!
    }

@Suppress("ObjectPropertyName")
private var _Rockylinux: ImageVector? = null

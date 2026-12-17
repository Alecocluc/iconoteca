package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jellyfin: ImageVector
    get() {
        if (_Jellyfin != null) {
            return _Jellyfin!!
        }
        _Jellyfin = ImageVector.Builder(
            name = "Jellyfin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0.002f)
                curveTo(8.826f, 0.002f, -1.398f, 18.537f, 0.16f, 21.666f)
                curveToRelative(1.56f, 3.129f, 22.14f, 3.094f, 23.682f, 0f)
                curveTo(25.384f, 18.573f, 15.177f, 0f, 12f, 0f)
                close()
                moveToRelative(7.76f, 18.949f)
                curveToRelative(-1.008f, 2.028f, -14.493f, 2.05f, -15.514f, 0f)
                curveTo(3.224f, 16.9f, 9.92f, 4.755f, 12.003f, 4.755f)
                curveToRelative(2.081f, 0f, 8.77f, 12.166f, 7.759f, 14.196f)
                close()
                moveTo(12f, 9.198f)
                curveToRelative(-1.054f, 0f, -4.446f, 6.15f, -3.93f, 7.189f)
                curveToRelative(0.518f, 1.04f, 7.348f, 1.027f, 7.86f, 0f)
                curveToRelative(0.511f, -1.027f, -2.874f, -7.19f, -3.93f, -7.19f)
                close()
            }
        }.build()
        return _Jellyfin!!
    }

@Suppress("ObjectPropertyName")
private var _Jellyfin: ImageVector? = null

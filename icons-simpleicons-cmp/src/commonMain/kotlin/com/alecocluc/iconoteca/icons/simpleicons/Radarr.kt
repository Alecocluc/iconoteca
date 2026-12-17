package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Radarr: ImageVector
    get() {
        if (_Radarr != null) {
            return _Radarr!!
        }
        _Radarr = ImageVector.Builder(
            name = "Radarr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.274f, 0f)
                curveTo(3.189f, 0.039f, 1.19f, 1.547f, 1.19f, 4.705f)
                lineToRelative(0.184f, 14.518f)
                curveToRelative(0f, 1.47f, 1.103f, 2.205f, 2.573f, 2.021f)
                lineTo(3.764f, 3.786f)
                curveToRelative(0f, -1.654f, 0.919f, -1.838f, 2.022f, -1.103f)
                lineToRelative(14.7f, 8.27f)
                curveToRelative(1.103f, 0.734f, 1.655f, 1.47f, 1.838f, 2.756f)
                curveToRelative(0.92f, -1.654f, 0.552f, -4.043f, -1.286f, -5.33f)
                lineTo(7.991f, 0.846f)
                arcTo(4.559f, 4.559f, 0f, false, false, 5.274f, 0.001f)
                close()
                moveToRelative(1.982f, 6.91f)
                lineToRelative(-0.184f, 10.107f)
                lineToRelative(9.004f, -5.146f)
                close()
                moveToRelative(13.598f, 6.064f)
                lineToRelative(-15.068f, 8.82f)
                curveToRelative(-0.92f, 0.552f, -2.022f, 0.736f, -3.124f, 0.368f)
                curveToRelative(0.918f, 1.47f, 3.307f, 2.389f, 5.145f, 1.47f)
                lineToRelative(12.68f, -7.35f)
                curveToRelative(1.102f, -0.736f, 1.286f, -2.022f, 0.367f, -3.308f)
                close()
            }
        }.build()
        return _Radarr!!
    }

@Suppress("ObjectPropertyName")
private var _Radarr: ImageVector? = null

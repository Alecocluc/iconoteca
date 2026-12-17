package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Geode: ImageVector
    get() {
        if (_Geode != null) {
            return _Geode!!
        }
        _Geode = ImageVector.Builder(
            name = "Geode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(-0.30206f, 0f, -0.60438f, 0.09583f, -0.85742f, 0.28906f)
                lineTo(0.5957f, 8.34375f)
                curveToRelative(-0.4705f, 0.3593f, -0.66703f, 0.97346f, -0.49218f, 1.53906f)
                lineToRelative(4.05664f, 13.1211f)
                curveToRelative(0.1829f, 0.59168f, 0.7303f, 0.99609f, 1.3496f, 0.99609f)
                horizontalLineToRelative(12.98047f)
                curveToRelative(0.61931f, 0f, 1.1667f, -0.40441f, 1.34961f, -0.9961f)
                lineToRelative(4.05664f, -13.12109f)
                curveToRelative(0.17485f, -0.5656f, -0.02168f, -1.17975f, -0.49218f, -1.53906f)
                lineToRelative(-0.97266f, -0.74219f)
                lineToRelative(-1.11914f, 3.51758f)
                lineToRelative(-3.07031f, 9.99024f)
                curveToRelative(-0.12005f, 0.3903f, -0.48032f, 0.65624f, -0.88868f, 0.65624f)
                horizontalLineTo(6.57813f)
                curveToRelative(-0.40836f, 0f, -0.76863f, -0.26593f, -0.88868f, -0.65624f)
                lineToRelative(-3.36132f, -10.9336f)
                curveToRelative(-0.11419f, -0.37133f, 0.01411f, -0.77514f, 0.32226f, -1.01172f)
                lineToRelative(8.74805f, -6.7168f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, 0.10937f, -0.07226f)
                lineTo(13.55273f, 0.82031f)
                lineToRelative(-0.6953f, -0.53125f)
                curveTo(12.60437f, 0.09583f, 12.30205f, 0f, 12f, 0f)
                moveToRelative(0.06836f, 4.75781f)
                curveToRelative(-0.16254f, 0f, -0.32493f, 0.05197f, -0.46094f, 0.15625f)
                lineToRelative(-6.52344f, 5.0039f)
                curveToRelative(-0.25142f, 0.19277f, -0.35688f, 0.52145f, -0.26367f, 0.82423f)
                lineToRelative(0.4336f, 1.4082f)
                lineToRelative(2.19726f, -1.61914f)
                lineToRelative(4.31445f, -3.37695f)
                curveToRelative(0.13717f, -0.10727f, 0.33159f, -0.10727f, 0.46875f, 0f)
                lineToRelative(4.70508f, 3.68164f)
                curveToRelative(0.12315f, 0.09628f, 0.17407f, 0.25661f, 0.1289f, 0.40625f)
                lineToRelative(-1.80858f, 5.99219f)
                curveToRelative(-0.0483f, 0.15993f, -0.19619f, 0.26953f, -0.36329f, 0.26953f)
                horizontalLineTo(9.10352f)
                arcToRelative(0.377f, 0.377f, 0f, false, true, -0.07618f, -0.0078f)
                horizontalLineTo(6.9004f)
                lineToRelative(0.42774f, 1.39257f)
                curveToRelative(0.0979f, 0.3179f, 0.39196f, 0.53516f, 0.7246f, 0.53516f)
                horizontalLineToRelative(8.0332f)
                curveToRelative(0.33265f, 0f, 0.62477f, -0.21725f, 0.72266f, -0.53516f)
                lineToRelative(2.50977f, -8.14648f)
                curveToRelative(0.09321f, -0.30278f, -0.01225f, -0.63146f, -0.26367f, -0.82422f)
                lineToRelative(-6.5254f, -5.00392f)
                curveToRelative(-0.136f, -0.10428f, -0.29839f, -0.15625f, -0.46093f, -0.15625f)
                close()
            }
        }.build()
        return _Geode!!
    }

@Suppress("ObjectPropertyName")
private var _Geode: ImageVector? = null

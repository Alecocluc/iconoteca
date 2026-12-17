package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WifiStrong: ImageVector
    get() {
        if (_WifiStrong != null) {
            return _WifiStrong!!
        }
        _WifiStrong = ImageVector.Builder(
            name = "WifiStrong",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 96f)
                curveToRelative(-90.9f, 0f, -173.2f, 36f, -233.7f, 94.6f)
                curveToRelative(-12.7f, 12.3f, -33f, 12f, -45.2f, -0.7f)
                reflectiveCurveToRelative(-12f, -33f, 0.7f, -45.2f)
                curveTo(81.7f, 74.9f, 179.9f, 32f, 288f, 32f)
                reflectiveCurveTo(494.3f, 74.9f, 566.3f, 144.7f)
                curveToRelative(12.7f, 12.3f, 13f, 32.6f, 0.7f, 45.2f)
                reflectiveCurveToRelative(-32.6f, 13f, -45.2f, 0.7f)
                curveTo(461.2f, 132f, 378.9f, 96f, 288f, 96f)
                close()
                moveTo(240f, 432f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveTo(168f, 326.2f)
                curveToRelative(-11.7f, 13.3f, -31.9f, 14.5f, -45.2f, 2.8f)
                reflectiveCurveToRelative(-14.5f, -31.9f, -2.8f, -45.2f)
                curveTo(161f, 237.4f, 221.1f, 208f, 288f, 208f)
                reflectiveCurveToRelative(127f, 29.4f, 168f, 75.8f)
                curveToRelative(11.7f, 13.3f, 10.4f, 33.5f, -2.8f, 45.2f)
                reflectiveCurveToRelative(-33.5f, 10.4f, -45.2f, -2.8f)
                curveTo(378.6f, 292.9f, 335.8f, 272f, 288f, 272f)
                reflectiveCurveToRelative(-90.6f, 20.9f, -120f, 54.2f)
                close()
            }
        }.build()
        return _WifiStrong!!
    }

@Suppress("ObjectPropertyName")
private var _WifiStrong: ImageVector? = null

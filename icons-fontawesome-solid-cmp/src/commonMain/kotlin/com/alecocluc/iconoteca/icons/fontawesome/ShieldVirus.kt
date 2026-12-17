package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShieldVirus: ImageVector
    get() {
        if (_ShieldVirus != null) {
            return _ShieldVirus!!
        }
        _ShieldVirus = ImageVector.Builder(
            name = "ShieldVirus",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.4f, 2.9f)
                curveTo(249.2f, 1f, 244.7f, 0f, 240f, 0f)
                reflectiveCurveToRelative(-9.2f, 1f, -13.4f, 2.9f)
                lineTo(38.3f, 82.8f)
                curveToRelative(-22f, 9.3f, -38.4f, 31f, -38.3f, 57.2f)
                curveToRelative(0.5f, 99.2f, 41.3f, 280.7f, 213.6f, 363.2f)
                curveToRelative(16.7f, 8f, 36.1f, 8f, 52.8f, 0f)
                curveToRelative(172.4f, -82.5f, 213.2f, -264f, 213.6f, -363.2f)
                curveToRelative(0.1f, -26.2f, -16.3f, -47.9f, -38.3f, -57.2f)
                lineTo(253.4f, 2.9f)
                close()
                moveTo(240f, 128f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                curveToRelative(0f, 22.9f, 27.7f, 34.4f, 43.9f, 18.2f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                curveToRelative(-16.2f, 16.2f, -4.7f, 43.9f, 18.2f, 43.9f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                curveToRelative(-22.9f, 0f, -34.4f, 27.7f, -18.2f, 43.9f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                curveToRelative(-16.2f, -16.2f, -43.9f, -4.7f, -43.9f, 18.2f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -22.9f, -27.7f, -34.4f, -43.9f, -18.2f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                curveToRelative(16.2f, -16.2f, 4.7f, -43.9f, -18.2f, -43.9f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                curveToRelative(22.9f, 0f, 34.4f, -27.7f, 18.2f, -43.9f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                curveToRelative(16.2f, 16.2f, 43.9f, 4.7f, 43.9f, -18.2f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(208f, 264f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(88f, 40f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _ShieldVirus!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldVirus: ImageVector? = null

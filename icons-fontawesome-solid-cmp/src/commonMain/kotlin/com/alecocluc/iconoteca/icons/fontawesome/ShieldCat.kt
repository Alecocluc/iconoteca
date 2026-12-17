package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShieldCat: ImageVector
    get() {
        if (_ShieldCat != null) {
            return _ShieldCat!!
        }
        _ShieldCat = ImageVector.Builder(
            name = "ShieldCat",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(269.4f, 2.9f)
                curveTo(265.2f, 1f, 260.7f, 0f, 256f, 0f)
                reflectiveCurveToRelative(-9.2f, 1f, -13.4f, 2.9f)
                lineTo(54.3f, 82.8f)
                curveToRelative(-22f, 9.3f, -38.4f, 31f, -38.3f, 57.2f)
                curveToRelative(0.5f, 99.2f, 41.3f, 280.7f, 213.6f, 363.2f)
                curveToRelative(16.7f, 8f, 36.1f, 8f, 52.8f, 0f)
                curveToRelative(172.4f, -82.5f, 213.2f, -264f, 213.6f, -363.2f)
                curveToRelative(0.1f, -26.2f, -16.3f, -47.9f, -38.3f, -57.2f)
                lineTo(269.4f, 2.9f)
                close()
                moveTo(160f, 154.4f)
                curveToRelative(0f, -5.8f, 4.7f, -10.4f, 10.4f, -10.4f)
                lineToRelative(0.2f, 0f)
                curveToRelative(3.4f, 0f, 6.5f, 1.6f, 8.5f, 4.3f)
                lineToRelative(40f, 53.3f)
                curveToRelative(3f, 4f, 7.8f, 6.4f, 12.8f, 6.4f)
                lineToRelative(48f, 0f)
                curveToRelative(5f, 0f, 9.8f, -2.4f, 12.8f, -6.4f)
                lineToRelative(40f, -53.3f)
                curveToRelative(2f, -2.7f, 5.2f, -4.3f, 8.5f, -4.3f)
                lineToRelative(0.2f, 0f)
                curveToRelative(5.8f, 0f, 10.4f, 4.7f, 10.4f, 10.4f)
                lineTo(352f, 272f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                reflectiveCurveToRelative(-96f, -43f, -96f, -96f)
                lineToRelative(0f, -117.6f)
                close()
                moveTo(216f, 288f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, -32f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, 32f)
                close()
                moveToRelative(96f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, -32f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, 32f, 0f)
                close()
            }
        }.build()
        return _ShieldCat!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCat: ImageVector? = null

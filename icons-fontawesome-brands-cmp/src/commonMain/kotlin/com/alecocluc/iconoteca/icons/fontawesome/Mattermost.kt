package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Mattermost: ImageVector
    get() {
        if (_Mattermost != null) {
            return _Mattermost!!
        }
        _Mattermost = ImageVector.Builder(
            name = "Mattermost",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(262.9f, 0.1f)
                lineToRelative(-35f, 41.4f)
                curveTo(163f, 53.2f, 107f, 97.5f, 85f, 162.5f)
                curveTo(52.3f, 259.1f, 107.2f, 365.1f, 207.6f, 399.1f)
                reflectiveCurveToRelative(208.4f, -16.9f, 241.1f, -113.6f)
                curveToRelative(21.9f, -64.8f, 4.5f, -133.7f, -39.5f, -182.3f)
                lineToRelative(-2.7f, -54.3f)
                curveTo(494.8f, 113f, 535.3f, 229.3f, 498.5f, 338.1f)
                curveTo(453.1f, 472f, 307.8f, 543.7f, 174f, 498.4f)
                reflectiveCurveTo(-31.7f, 307.8f, 13.6f, 173.9f)
                curveTo(50.5f, 65f, 153.6f, -2.9f, 262.9f, 0.1f)
                close()
                moveToRelative(71.8f, 23.6f)
                curveToRelative(1.4f, 0.5f, 2.5f, 1.5f, 3.2f, 2.7f)
                curveToRelative(0f, 0.1f, 0.1f, 0.1f, 0.2f, 0.2f)
                reflectiveCurveToRelative(0.1f, 0.2f, 0.1f, 0.3f)
                curveToRelative(0.3f, 0.6f, 0.6f, 1.4f, 0.8f, 2.3f)
                curveToRelative(0.6f, 4.3f, 0.4f, 22.1f, 0.4f, 22.5f)
                lineToRelative(1f, 37.9f)
                lineToRelative(1.5f, 43.7f)
                lineToRelative(1.9f, 76f)
                curveToRelative(0f, 0.7f, 0.5f, 35.2f, -23.4f, 58.7f)
                curveToRelative(-24.2f, 23.7f, -54f, 21.6f, -73.3f, 15f)
                reflectiveCurveToRelative(-44.3f, -22.9f, -49.2f, -56.5f)
                reflectiveCurveToRelative(17f, -60.8f, 17f, -60.8f)
                lineTo(262.4f, 106.3f)
                lineTo(290.1f, 72.5f)
                lineTo(314f, 43f)
                curveToRelative(0.2f, -0.3f, 11f, -14.7f, 14f, -17.7f)
                curveToRelative(0.6f, -0.6f, 1.3f, -1f, 1.9f, -1.3f)
                curveToRelative(0.1f, -0.1f, 0.3f, -0.2f, 0.4f, -0.2f)
                lineToRelative(0.1f, 0f)
                curveToRelative(1.3f, -0.6f, 2.8f, -0.7f, 4.3f, -0.2f)
                close()
            }
        }.build()
        return _Mattermost!!
    }

@Suppress("ObjectPropertyName")
private var _Mattermost: ImageVector? = null

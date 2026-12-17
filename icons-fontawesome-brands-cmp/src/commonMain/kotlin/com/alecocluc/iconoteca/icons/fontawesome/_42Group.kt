package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands._42Group: ImageVector
    get() {
        if (__42Group != null) {
            return __42Group!!
        }
        __42Group = ImageVector.Builder(
            name = "_42Group",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 96f)
                lineToRelative(0f, 320f)
                curveToRelative(21f, 0f, 41.8f, -4.1f, 61.2f, -12.2f)
                reflectiveCurveToRelative(37f, -19.8f, 51.9f, -34.7f)
                reflectiveCurveToRelative(26.6f, -32.5f, 34.7f, -51.9f)
                reflectiveCurveToRelative(12.2f, -40.2f, 12.2f, -61.2f)
                reflectiveCurveToRelative(-4.1f, -41.8f, -12.2f, -61.2f)
                reflectiveCurveToRelative(-19.8f, -37.1f, -34.7f, -51.9f)
                reflectiveCurveToRelative(-32.5f, -26.6f, -51.9f, -34.7f)
                reflectiveCurveToRelative(-40.2f, -12.2f, -61.2f, -12.2f)
                close()
                moveTo(0f, 256f)
                lineTo(160f, 416f)
                lineTo(320f, 256f)
                lineTo(160f, 96f)
                lineTo(0f, 256f)
                close()
                moveToRelative(480f, 0f)
                curveToRelative(0f, 21f, 4.1f, 41.8f, 12.2f, 61.2f)
                reflectiveCurveToRelative(19.8f, 37f, 34.7f, 51.9f)
                reflectiveCurveToRelative(32.5f, 26.6f, 51.9f, 34.7f)
                reflectiveCurveToRelative(40.2f, 12.2f, 61.2f, 12.2f)
                lineToRelative(0f, -320f)
                curveToRelative(-42.4f, 0f, -83.1f, 16.9f, -113.1f, 46.9f)
                reflectiveCurveTo(480f, 213.6f, 480f, 256f)
                close()
            }
        }.build()
        return __42Group!!
    }

@Suppress("ObjectPropertyName")
private var __42Group: ImageVector? = null

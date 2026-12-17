package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChartArea: ImageVector
    get() {
        if (_ChartArea != null) {
            return _ChartArea!!
        }
        _ChartArea = ImageVector.Builder(
            name = "ChartArea",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 336f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(400f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(80f, 480f)
                curveToRelative(-44.2f, 0f, -80f, -35.8f, -80f, -80f)
                lineTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                close()
                moveTo(240f, 96f)
                curveToRelative(6.7f, 0f, 13.1f, 2.8f, 17.7f, 7.8f)
                lineTo(328.8f, 181.3f)
                lineTo(375f, 135f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(64f, 64f)
                curveToRelative(4.5f, 4.5f, 7f, 10.6f, 7f, 17f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-304f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -6f, 2.3f, -11.8f, 6.3f, -16.2f)
                lineToRelative(88f, -96f)
                curveToRelative(4.5f, -5f, 11f, -7.8f, 17.7f, -7.8f)
                close()
            }
        }.build()
        return _ChartArea!!
    }

@Suppress("ObjectPropertyName")
private var _ChartArea: ImageVector? = null

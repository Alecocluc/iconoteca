package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 24f)
                curveTo(48f, 10.7f, 37.3f, 0f, 24f, 0f)
                reflectiveCurveTo(0f, 10.7f, 0f, 24f)
                lineTo(0f, 488f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -100f)
                lineToRelative(80.3f, -20.1f)
                curveToRelative(41.1f, -10.3f, 84.6f, -5.5f, 122.5f, 13.4f)
                curveToRelative(44.2f, 22.1f, 95.5f, 24.8f, 141.7f, 7.4f)
                lineToRelative(34.7f, -13f)
                curveToRelative(12.5f, -4.7f, 20.8f, -16.6f, 20.8f, -30f)
                lineToRelative(0f, -279.7f)
                curveToRelative(0f, -23f, -24.2f, -38f, -44.8f, -27.7f)
                lineToRelative(-9.6f, 4.8f)
                curveToRelative(-46.3f, 23.2f, -100.8f, 23.2f, -147.1f, 0f)
                curveToRelative(-35.1f, -17.6f, -75.4f, -22f, -113.5f, -12.5f)
                lineTo(48f, 52f)
                lineTo(48f, 24f)
                close()
                moveToRelative(0f, 77.5f)
                lineToRelative(96.6f, -24.2f)
                curveToRelative(27f, -6.7f, 55.5f, -3.6f, 80.4f, 8.8f)
                curveToRelative(54.9f, 27.4f, 118.7f, 29.7f, 175f, 6.8f)
                lineToRelative(0f, 241.8f)
                lineToRelative(-24.4f, 9.1f)
                curveToRelative(-33.7f, 12.6f, -71.2f, 10.7f, -103.4f, -5.4f)
                curveToRelative(-48.2f, -24.1f, -103.3f, -30.1f, -155.6f, -17.1f)
                lineToRelative(-68.6f, 17.2f)
                lineToRelative(0f, -237f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TowerCell: ImageVector
    get() {
        if (_TowerCell != null) {
            return _TowerCell!!
        }
        _TowerCell = ImageVector.Builder(
            name = "TowerCell",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(59.6f, 9.8f)
                curveTo(47.3f, 4.8f, 33.3f, 10.7f, 28.4f, 23f)
                curveTo(15.2f, 55.5f, 8f, 90.9f, 8f, 128f)
                reflectiveCurveToRelative(7.2f, 72.5f, 20.4f, 105f)
                curveToRelative(5f, 12.3f, 19f, 18.2f, 31.3f, 13.2f)
                reflectiveCurveToRelative(18.2f, -19f, 13.2f, -31.3f)
                curveTo(62f, 188.2f, 56f, 158.8f, 56f, 128f)
                reflectiveCurveToRelative(6f, -60.2f, 16.9f, -87f)
                curveToRelative(5f, -12.3f, -1f, -26.3f, -13.2f, -31.3f)
                close()
                moveToRelative(456.8f, 0f)
                curveToRelative(-12.3f, 5f, -18.2f, 19f, -13.2f, 31.3f)
                curveToRelative(10.9f, 26.8f, 16.9f, 56.2f, 16.9f, 87f)
                reflectiveCurveToRelative(-6f, 60.2f, -16.9f, 87f)
                curveToRelative(-5f, 12.3f, 1f, 26.3f, 13.2f, 31.3f)
                reflectiveCurveToRelative(26.3f, -1f, 31.3f, -13.2f)
                curveToRelative(13.1f, -32.5f, 20.4f, -67.9f, 20.4f, -105f)
                reflectiveCurveToRelative(-7.2f, -72.5f, -20.4f, -105f)
                curveToRelative(-5f, -12.3f, -19f, -18.2f, -31.3f, -13.2f)
                close()
                moveTo(340.1f, 165.2f)
                curveToRelative(7.5f, -10.5f, 11.9f, -23.3f, 11.9f, -37.2f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                reflectiveCurveToRelative(-64f, 28.7f, -64f, 64f)
                curveToRelative(0f, 13.9f, 4.4f, 26.7f, 11.9f, 37.2f)
                lineTo(98.9f, 466.8f)
                curveToRelative(-7.3f, 16.1f, -0.2f, 35.1f, 15.9f, 42.4f)
                reflectiveCurveToRelative(35.1f, 0.2f, 42.4f, -15.9f)
                lineToRelative(20.6f, -45.2f)
                lineToRelative(220.6f, 0f)
                lineToRelative(20.6f, 45.2f)
                curveToRelative(7.3f, 16.1f, 26.3f, 23.2f, 42.4f, 15.9f)
                reflectiveCurveToRelative(23.2f, -26.3f, 15.9f, -42.4f)
                lineTo(340.1f, 165.2f)
                close()
                moveTo(376.5f, 400f)
                lineToRelative(-177f, 0f)
                lineToRelative(21.8f, -48f)
                lineToRelative(133.3f, 0f)
                lineToRelative(21.8f, 48f)
                close()
                moveTo(288f, 205.3f)
                lineToRelative(44.8f, 98.7f)
                lineToRelative(-89.7f, 0f)
                lineToRelative(44.8f, -98.7f)
                close()
                moveTo(163.3f, 73.6f)
                curveToRelative(5.3f, -12.1f, -0.2f, -26.3f, -12.4f, -31.6f)
                reflectiveCurveToRelative(-26.3f, 0.2f, -31.6f, 12.4f)
                curveTo(109.5f, 77f, 104f, 101.9f, 104f, 128f)
                reflectiveCurveToRelative(5.5f, 51f, 15.3f, 73.6f)
                curveToRelative(5.3f, 12.1f, 19.5f, 17.7f, 31.6f, 12.4f)
                reflectiveCurveToRelative(17.7f, -19.5f, 12.4f, -31.6f)
                curveTo(156f, 165.8f, 152f, 147.4f, 152f, 128f)
                reflectiveCurveToRelative(4f, -37.8f, 11.3f, -54.4f)
                close()
                moveTo(456.7f, 54.4f)
                curveToRelative(-5.3f, -12.1f, -19.5f, -17.7f, -31.6f, -12.4f)
                reflectiveCurveToRelative(-17.7f, 19.5f, -12.4f, 31.6f)
                curveTo(420f, 90.2f, 424f, 108.6f, 424f, 128f)
                reflectiveCurveToRelative(-4f, 37.8f, -11.3f, 54.4f)
                curveToRelative(-5.3f, 12.1f, 0.2f, 26.3f, 12.4f, 31.6f)
                reflectiveCurveToRelative(26.3f, -0.2f, 31.6f, -12.4f)
                curveTo(466.5f, 179f, 472f, 154.1f, 472f, 128f)
                reflectiveCurveToRelative(-5.5f, -51f, -15.3f, -73.6f)
                close()
            }
        }.build()
        return _TowerCell!!
    }

@Suppress("ObjectPropertyName")
private var _TowerCell: ImageVector? = null

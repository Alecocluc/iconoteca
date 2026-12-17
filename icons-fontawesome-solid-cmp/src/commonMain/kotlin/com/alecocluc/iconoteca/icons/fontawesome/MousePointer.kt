package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MousePointer: ImageVector
    get() {
        if (_MousePointer != null) {
            return _MousePointer!!
        }
        _MousePointer = ImageVector.Builder(
            name = "MousePointer",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(77.3f, 2.5f)
                curveToRelative(8.1f, -4.1f, 17.9f, -3.2f, 25.1f, 2.3f)
                lineToRelative(320f, 239.9f)
                curveToRelative(8.3f, 6.2f, 11.6f, 17f, 8.4f, 26.8f)
                reflectiveCurveToRelative(-12.4f, 16.4f, -22.8f, 16.4f)
                lineToRelative(-152.3f, 0f)
                lineToRelative(88.9f, 177.7f)
                curveToRelative(7.9f, 15.8f, 1.5f, 35f, -14.3f, 42.9f)
                reflectiveCurveToRelative(-35f, 1.5f, -42.9f, -14.3f)
                lineToRelative(-88.9f, -177.7f)
                lineToRelative(-91.3f, 121.8f)
                curveToRelative(-6.2f, 8.3f, -17f, 11.6f, -26.8f, 8.4f)
                reflectiveCurveTo(64f, 434.3f, 64f, 424f)
                lineTo(64f, 24f)
                curveToRelative(0f, -9.1f, 5.1f, -17.4f, 13.3f, -21.5f)
                close()
            }
        }.build()
        return _MousePointer!!
    }

@Suppress("ObjectPropertyName")
private var _MousePointer: ImageVector? = null

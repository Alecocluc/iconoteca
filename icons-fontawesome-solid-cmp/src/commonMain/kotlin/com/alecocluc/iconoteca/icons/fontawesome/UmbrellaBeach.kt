package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UmbrellaBeach: ImageVector
    get() {
        if (_UmbrellaBeach != null) {
            return _UmbrellaBeach!!
        }
        _UmbrellaBeach = ImageVector.Builder(
            name = "UmbrellaBeach",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(497.5f, 341.1f)
                curveToRelative(-5.9f, 16.7f, -25.3f, 23f, -41.1f, 15.1f)
                lineToRelative(-178.2f, -89.1f)
                lineToRelative(-1.6f, 3.2f)
                lineToRelative(-88.8f, 177.7f)
                lineToRelative(292.2f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(84.2f, 0f)
                lineToRelative(103.2f, -206.3f)
                lineToRelative(1.6f, -3.2f)
                lineToRelative(-165.4f, -82.7f)
                curveToRelative(-15.8f, -7.9f, -22.4f, -27.3f, -12.5f, -42f)
                curveToRelative(45.9f, -68.6f, 124.1f, -113.8f, 212.9f, -113.8f)
                curveToRelative(141.4f, 0f, 256f, 114.6f, 256f, 256f)
                curveToRelative(0f, 29.8f, -5.1f, 58.5f, -14.5f, 85.1f)
                close()
            }
        }.build()
        return _UmbrellaBeach!!
    }

@Suppress("ObjectPropertyName")
private var _UmbrellaBeach: ImageVector? = null

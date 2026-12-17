package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Satellite: ImageVector
    get() {
        if (_Satellite != null) {
            return _Satellite!!
        }
        _Satellite = ImageVector.Builder(
            name = "Satellite",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199f, 7f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(89.4f, 89.4f)
                lineToRelative(55f, -55f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(48f, 48f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-55f, 55f)
                lineToRelative(89.4f, 89.4f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-96f, 96f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-89.4f, -89.4f)
                lineToRelative(-15.5f, 15.5f)
                curveToRelative(11.4f, 24.6f, 17.8f, 52f, 17.8f, 80.9f)
                curveToRelative(0f, 31.7f, -7.7f, 61.5f, -21.2f, 87.8f)
                curveToRelative(-4.7f, 9f, -16.7f, 10.3f, -23.8f, 3.1f)
                lineToRelative(-96.3f, -96.3f)
                lineToRelative(-60f, 60f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(60f, -60f)
                lineToRelative(-96.3f, -96.3f)
                curveToRelative(-7.2f, -7.2f, -5.9f, -19.2f, 3.1f, -23.8f)
                curveToRelative(26.3f, -13.6f, 56.2f, -21.2f, 87.8f, -21.2f)
                curveToRelative(28.9f, 0f, 56.3f, 6.4f, 80.9f, 17.8f)
                lineTo(192.4f, 226.3f)
                lineTo(103f, 137f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineTo(199f, 7f)
                close()
                moveToRelative(17f, 50.9f)
                lineToRelative(-62.1f, 62.1f)
                lineToRelative(72.4f, 72.4f)
                lineToRelative(62.1f, -62.1f)
                lineToRelative(-72.4f, -72.4f)
                close()
                moveTo(392f, 358.1f)
                lineToRelative(62.1f, -62.1f)
                lineToRelative(-72.4f, -72.4f)
                lineToRelative(-62.1f, 62.1f)
                lineToRelative(72.4f, 72.4f)
                close()
            }
        }.build()
        return _Satellite!!
    }

@Suppress("ObjectPropertyName")
private var _Satellite: ImageVector? = null

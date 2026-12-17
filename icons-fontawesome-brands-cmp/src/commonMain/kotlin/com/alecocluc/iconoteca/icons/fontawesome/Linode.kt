package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Linode: ImageVector
    get() {
        if (_Linode != null) {
            return _Linode!!
        }
        _Linode = ImageVector.Builder(
            name = "Linode",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(366.3f, 186.9f)
                lineToRelative(-59.5f, 36.9f)
                lineToRelative(-0.8f, 36.9f)
                lineToRelative(-29.3f, -19.3f)
                lineToRelative(-39.4f, 24.3f)
                curveToRelative(2.2f, 55.2f, 2.5f, 59.3f, 2.5f, 59.5f)
                lineToRelative(-97.2f, 65.4f)
                lineToRelative(-15.1f, -104.7f)
                lineToRelative(108.1f, -62f)
                lineToRelative(-40.2f, -26f)
                lineToRelative(-75.4f, 38.5f)
                lineToRelative(-21f, -143.3f)
                lineToRelative(129f, -49.4f)
                lineToRelative(-91.3f, -43.6f)
                lineToRelative(-125.7f, 39.4f)
                lineToRelative(27.7f, 134.9f)
                lineToRelative(41.9f, 32.7f)
                lineToRelative(-31.8f, 15.1f)
                lineToRelative(20.9f, 101.4f)
                lineToRelative(29.3f, 27.7f)
                lineToRelative(-20.9f, 12.6f)
                lineToRelative(16.8f, 78.8f)
                lineToRelative(66.2f, 69.6f)
                curveToRelative(-10.8f, -74.8f, -11.7f, -78.6f, -11.7f, -78.8f)
                lineToRelative(77.9f, -55.3f)
                curveTo(244f, 365.4f, 242.3f, 367f, 242.3f, 367f)
                lineToRelative(0.8f, 24.3f)
                lineToRelative(33.5f, 28.5f)
                lineToRelative(-0.8f, -77.1f)
                lineToRelative(46.9f, -33.5f)
                lineToRelative(26.8f, -18.4f)
                lineToRelative(-2.5f, 36f)
                lineToRelative(25.1f, 17.6f)
                lineToRelative(6.7f, -74.6f)
                lineToRelative(58.7f, -43.6f)
                lineToRelative(-71.2f, -39.4f)
                close()
            }
        }.build()
        return _Linode!!
    }

@Suppress("ObjectPropertyName")
private var _Linode: ImageVector? = null

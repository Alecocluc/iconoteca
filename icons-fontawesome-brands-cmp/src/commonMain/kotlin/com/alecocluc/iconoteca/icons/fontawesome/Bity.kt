package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Bity: ImageVector
    get() {
        if (_Bity != null) {
            return _Bity!!
        }
        _Bity = ImageVector.Builder(
            name = "Bity",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(86.5f, 67.2f)
                curveToRelative(95.4f, -89.2f, 246.1f, -91.2f, 343.1f, 3.8f)
                curveToRelative(14.3f, 14.1f, -6.4f, 37.1f, -22.4f, 21.5f)
                curveToRelative(-84.8f, -82.4f, -215.8f, -80.3f, -298.9f, -3.2f)
                curveToRelative(-16.3f, 15.1f, -36.5f, -8.3f, -21.8f, -22.1f)
                close()
                moveToRelative(98.9f, 418.6f)
                curveToRelative(19.3f, 5.7f, 29.3f, -23.6f, 7.9f, -30f)
                curveToRelative(-112.2f, -33.9f, -175.8f, -149.7f, -147.5f, -261f)
                curveToRelative(5f, -19.6f, -24.9f, -28.1f, -30.2f, -7.1f)
                curveToRelative(-32.1f, 127.4f, 41.1f, 259.8f, 169.8f, 298.1f)
                close()
                moveToRelative(148.1f, -2f)
                curveToRelative(121.9f, -40.2f, 192.9f, -166.9f, 164.4f, -291f)
                curveToRelative(-4.5f, -19.7f, -34.9f, -13.8f, -30f, 7.9f)
                curveToRelative(24.2f, 107.7f, -37.1f, 217.9f, -143.2f, 253.4f)
                curveToRelative(-21.2f, 7f, -10.4f, 36f, 8.8f, 29.7f)
                close()
                moveToRelative(-62.9f, -79f)
                lineToRelative(0.2f, -71.8f)
                curveToRelative(0f, -8.2f, -6.6f, -14.8f, -14.8f, -14.8f)
                reflectiveCurveToRelative(-14.8f, 6.7f, -14.8f, 14.8f)
                lineToRelative(-0.2f, 71.8f)
                curveToRelative(0f, 8.2f, 6.6f, 14.8f, 14.8f, 14.8f)
                reflectiveCurveToRelative(14.8f, -6.6f, 14.8f, -14.8f)
                close()
                moveToRelative(71f, -269f)
                curveToRelative(2.1f, 90.9f, 4.7f, 131.9f, -85.5f, 132.5f)
                curveToRelative(-92.5f, -0.7f, -86.9f, -44.3f, -85.5f, -132.5f)
                curveToRelative(0f, -21.8f, -32.5f, -19.6f, -32.5f, 0f)
                lineToRelative(0f, 71.6f)
                curveToRelative(0f, 69.3f, 60.7f, 90.9f, 118f, 90.1f)
                curveToRelative(57.3f, 0.8f, 118f, -20.8f, 118f, -90.1f)
                lineToRelative(0f, -71.6f)
                curveToRelative(0f, -19.6f, -32.5f, -21.8f, -32.5f, 0f)
                close()
            }
        }.build()
        return _Bity!!
    }

@Suppress("ObjectPropertyName")
private var _Bity: ImageVector? = null

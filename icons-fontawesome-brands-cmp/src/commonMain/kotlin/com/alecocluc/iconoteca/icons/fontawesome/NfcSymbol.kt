package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.NfcSymbol: ImageVector
    get() {
        if (_NfcSymbol != null) {
            return _NfcSymbol!!
        }
        _NfcSymbol = ImageVector.Builder(
            name = "NfcSymbol",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360.9f, 32.4f)
                curveToRelative(7.7f, -1.3f, 15.7f, 0.5f, 21.2f, 5f)
                curveToRelative(84.1f, 58.7f, 129.9f, 136.3f, 129.9f, 217.7f)
                curveToRelative(0f, 83.1f, -45.8f, 160.8f, -129.9f, 219.5f)
                curveToRelative(-4.8f, 4f, -11.7f, 5.9f, -18.6f, 5.3f)
                curveToRelative(-7f, -0.6f, -13.5f, -3.6f, -18.4f, -8.5f)
                lineTo(161.7f, 288.7f)
                curveToRelative(-5.6f, -5.5f, -8.7f, -13f, -9.6f, -20.9f)
                curveToRelative(0f, -7.8f, 4f, -15.3f, 9.5f, -20.9f)
                curveToRelative(5.6f, -5.5f, 13.1f, -8.7f, 20.9f, -8.7f)
                curveToRelative(7.9f, 0f, 15.4f, 3.1f, 20.9f, 8.6f)
                lineTo(368.5f, 411.2f)
                curveToRelative(54.6f, -44.7f, 84.3f, -99.2f, 84.3f, -156.1f)
                curveToRelative(0f, -61.6f, -36.9f, -122.2f, -103.9f, -169.3f)
                curveToRelative(-6.4f, -4.5f, -10.8f, -11.4f, -12.1f, -19.1f)
                curveToRelative(-1.4f, -7.7f, 0.4f, -15.7f, 5f, -22.1f)
                curveToRelative(4.5f, -6.4f, 11.4f, -10.8f, 19.1f, -12.1f)
                close()
                moveToRelative(-206f, 447.2f)
                curveToRelative(-7.7f, 1.3f, -15.6f, -0.5f, -22.1f, -5f)
                curveToRelative(-83.1f, -58.7f, -129f, -136.4f, -129f, -219.5f)
                curveToRelative(0f, -81.4f, 45.8f, -159f, 129f, -217.7f)
                curveToRelative(5.7f, -4f, 12.6f, -5.9f, 19.6f, -5.3f)
                curveToRelative(6.9f, 0.6f, 13.4f, 3.6f, 18.3f, 8.5f)
                lineTo(354.1f, 223.3f)
                curveToRelative(5.6f, 5.5f, 8.7f, 13f, 8.7f, 20.9f)
                curveToRelative(0.1f, 6.9f, -3f, 15.3f, -8.6f, 20.9f)
                curveToRelative(-5.5f, 5.5f, -13f, 8.7f, -20.9f, 8.7f)
                curveToRelative(-7.8f, 0f, -16.2f, -3.1f, -20.9f, -8.6f)
                lineTo(147.3f, 100.7f)
                curveToRelative(-54.6f, 45.2f, -84.3f, 99.2f, -84.3f, 154.4f)
                curveToRelative(0f, 63.4f, 36.9f, 124f, 103.1f, 171.1f)
                curveToRelative(7.3f, 4.6f, 11.6f, 11.4f, 13f, 19.2f)
                curveToRelative(1.3f, 7.7f, -0.5f, 15.7f, -5f, 22.1f)
                reflectiveCurveToRelative(-11.4f, 10.7f, -19.2f, 12.1f)
                close()
            }
        }.build()
        return _NfcSymbol!!
    }

@Suppress("ObjectPropertyName")
private var _NfcSymbol: ImageVector? = null

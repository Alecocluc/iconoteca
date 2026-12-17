package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.InternetExplorer: ImageVector
    get() {
        if (_InternetExplorer != null) {
            return _InternetExplorer!!
        }
        _InternetExplorer = ImageVector.Builder(
            name = "InternetExplorer",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(483.1f, 159.7f)
                curveToRelative(10.9f, -24.6f, 21.4f, -60.4f, 21.4f, -87.9f)
                curveToRelative(0f, -72.7f, -79.6f, -98.4f, -209.7f, -38.6f)
                curveToRelative(-107.6f, -7.2f, -211.2f, 73.7f, -237.1f, 186.5f)
                curveToRelative(30.9f, -34.9f, 78.3f, -82.3f, 122f, -101.2f)
                curveToRelative(-54.3f, 48.3f, -100.6f, 109.4f, -135.7f, 173.2f)
                curveToRelative(-20.7f, 37.9f, -44f, 99.2f, -44f, 145f)
                curveToRelative(0f, 98.6f, 92.9f, 86.5f, 180.3f, 42f)
                curveToRelative(31.4f, 15.4f, 66.6f, 15.6f, 101.7f, 15.6f)
                curveToRelative(97.1f, 0f, 184.2f, -54.3f, 216.8f, -146f)
                lineToRelative(-120.8f, 0f)
                curveToRelative(-52.5f, 88.6f, -196.8f, 53f, -196.8f, -47.4f)
                lineToRelative(328.8f, 0f)
                curveToRelative(6.4f, -43.6f, -1.7f, -95.7f, -26.9f, -141.2f)
                close()
                moveTo(64.6f, 346.9f)
                curveTo(82.3f, 398f, 118.3f, 442.7f, 164.8f, 470.2f)
                curveTo(76.1f, 519.1f, -8.4f, 499.3f, 64.6f, 346.9f)
                close()
                moveTo(180.5f, 238f)
                curveToRelative(2f, -55.2f, 50.3f, -94.9f, 104f, -94.9f)
                curveToRelative(53.4f, 0f, 102f, 39.7f, 104f, 94.9f)
                lineToRelative(-208f, 0f)
                close()
                moveTo(365.1f, 50.4f)
                curveToRelative(21.4f, -10.3f, 48.6f, -22f, 72.6f, -22f)
                curveToRelative(31.4f, 0f, 54.3f, 21.7f, 54.3f, 53.7f)
                curveToRelative(0f, 20f, -7.4f, 49f, -14.6f, 67.9f)
                curveToRelative(-26.3f, -42.3f, -66f, -81.6f, -112.3f, -99.6f)
                close()
            }
        }.build()
        return _InternetExplorer!!
    }

@Suppress("ObjectPropertyName")
private var _InternetExplorer: ImageVector? = null

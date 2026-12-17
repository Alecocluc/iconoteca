package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Threads: ImageVector
    get() {
        if (_Threads != null) {
            return _Threads!!
        }
        _Threads = ImageVector.Builder(
            name = "Threads",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340.8f, 238f)
                curveToRelative(-0.6f, -69.6f, -38.3f, -111.5f, -102f, -111.5f)
                curveToRelative(-42.5f, 0f, -78.3f, 19.2f, -97.1f, 49.9f)
                lineToRelative(41.2f, 28.7f)
                curveToRelative(10.7f, -16.8f, 25.4f, -30.8f, 52.4f, -30.8f)
                curveToRelative(30.5f, 0f, 46.3f, 17f, 50.8f, 48.5f)
                curveToRelative(-14.7f, -2.3f, -29.5f, -3.5f, -44.6f, -3.5f)
                curveToRelative(-82.4f, 0f, -121.1f, 37.3f, -121.1f, 86.6f)
                reflectiveCurveToRelative(38.8f, 79.7f, 95.9f, 79.7f)
                curveToRelative(62.7f, 0f, 100.1f, -42.2f, 115.4f, -94.5f)
                curveToRelative(15.9f, 7.2f, 26.9f, 24f, 26.9f, 49.3f)
                curveToRelative(0f, 67.6f, -78f, 104.5f, -144.1f, 104.5f)
                curveToRelative(-97.5f, 0f, -161.3f, -64f, -161.3f, -168.2f)
                curveToRelative(0f, -127.6f, 84.3f, -209.4f, 197.6f, -209.4f)
                curveToRelative(76f, 0f, 113.6f, 33.4f, 139.2f, 78.1f)
                lineTo(432f, 115.9f)
                curveToRelative(-27.8f, -58f, -89.9f, -99.5f, -183.1f, -99.5f)
                curveToRelative(-148.5f, 0f, -249.5f, 105.4f, -249.5f, 258.2f)
                curveToRelative(0f, 139.8f, 98.9f, 220.9f, 216.7f, 220.9f)
                curveToRelative(97.4f, 0f, 195.8f, -56.8f, 195.8f, -154f)
                curveToRelative(0f, -50.8f, -29.2f, -84.5f, -71.2f, -103.5f)
                close()
                moveTo(214.4f, 334.9f)
                curveToRelative(-21.5f, 0f, -40.4f, -10.2f, -40.4f, -29f)
                curveToRelative(0f, -29.6f, 36.4f, -38.6f, 72f, -38.6f)
                curveToRelative(13.5f, 0f, 26.8f, 0.9f, 38.5f, 3.5f)
                curveToRelative(-8.4f, 38.5f, -33.4f, 64.2f, -70f, 64.2f)
                lineToRelative(0f, 0f)
                close()
            }
        }.build()
        return _Threads!!
    }

@Suppress("ObjectPropertyName")
private var _Threads: ImageVector? = null

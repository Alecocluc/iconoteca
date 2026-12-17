package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Algolia: ImageVector
    get() {
        if (_Algolia != null) {
            return _Algolia!!
        }
        _Algolia = ImageVector.Builder(
            name = "Algolia",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(-139.9f, 0f, -254f, 112.7f, -256f, 252.1f)
                curveToRelative(-2f, 141.5f, 112.9f, 258.7f, 254.5f, 259.5f)
                curveToRelative(43.7f, 0.3f, 85.9f, -10.4f, 123.3f, -30.7f)
                curveToRelative(3.6f, -2f, 4.2f, -7f, 1.1f, -9.7f)
                lineToRelative(-24f, -21.2f)
                curveToRelative(-4.9f, -4.3f, -11.8f, -5.5f, -17.8f, -3f)
                curveToRelative(-26.1f, 11.1f, -54.5f, 16.8f, -83.7f, 16.4f)
                curveToRelative(-114.4f, -1.5f, -206.9f, -96.6f, -205.1f, -211f)
                curveToRelative(1.8f, -112.9f, 94.3f, -204.2f, 207.7f, -204.2f)
                lineToRelative(207.7f, 0f)
                lineToRelative(0f, 369f)
                lineToRelative(-117.8f, -104.7f)
                curveToRelative(-3.8f, -3.4f, -9.7f, -2.7f, -12.7f, 1.3f)
                curveToRelative(-18.9f, 25f, -49.7f, 40.6f, -83.9f, 38.2f)
                curveToRelative(-47.5f, -3.3f, -85.9f, -41.5f, -89.5f, -88.9f)
                curveToRelative(-4.2f, -56.6f, 40.6f, -103.9f, 96.3f, -103.9f)
                curveToRelative(50.4f, 0f, 91.9f, 38.8f, 96.2f, 88f)
                curveToRelative(0.4f, 4.4f, 2.4f, 8.5f, 5.7f, 11.4f)
                lineToRelative(30.7f, 27.2f)
                curveToRelative(3.5f, 3.1f, 9f, 1.2f, 9.9f, -3.4f)
                curveToRelative(2.2f, -11.8f, 3f, -24.2f, 2.1f, -36.8f)
                curveToRelative(-4.9f, -72f, -63.3f, -130f, -135.4f, -134.4f)
                curveToRelative(-82.7f, -5.1f, -151.8f, 59.5f, -154f, 140.6f)
                curveToRelative(-2.1f, 78.9f, 62.6f, 147f, 141.6f, 148.7f)
                curveToRelative(33f, 0.7f, 63.6f, -9.6f, 88.3f, -27.6f)
                lineTo(495f, 509.4f)
                curveToRelative(6.6f, 5.8f, 17f, 1.2f, 17f, -7.7f)
                lineToRelative(0f, -492f)
                curveToRelative(0f, -5.4f, -4.4f, -9.7f, -9.7f, -9.7f)
                lineTo(256f, 0f)
                close()
            }
        }.build()
        return _Algolia!!
    }

@Suppress("ObjectPropertyName")
private var _Algolia: ImageVector? = null

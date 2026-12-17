package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Forumbee: ImageVector
    get() {
        if (_Forumbee != null) {
            return _Forumbee!!
        }
        _Forumbee = ImageVector.Builder(
            name = "Forumbee",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.8f, 309.7f)
                curveTo(2f, 292.7f, 0f, 275.5f, 0f, 258.3f)
                curveTo(0f, 135f, 99.8f, 35f, 223.1f, 35f)
                curveTo(239.7f, 35f, 256.4f, 37f, 272.4f, 40.5f)
                curveTo(149f, 87.5f, 51.9f, 186f, 5.8f, 309.7f)
                close()
                moveTo(398.7f, 120.5f)
                curveToRelative(-13.7f, -17.5f, -29.7f, -32.7f, -47.8f, -45.3f)
                curveToRelative(-149.6f, 44.3f, -266.3f, 162.1f, -309.7f, 312f)
                curveToRelative(12.5f, 18.1f, 28f, 35.6f, 45.2f, 49f)
                curveToRelative(43.1f, -151.3f, 161.2f, -271.7f, 312.3f, -315.7f)
                close()
                moveToRelative(15.8f, 252.7f)
                curveToRelative(15.2f, -25.1f, 25.4f, -53.7f, 29.5f, -82.8f)
                curveToRelative(-79.4f, 42.9f, -145f, 110.6f, -187.6f, 190.3f)
                curveToRelative(30f, -4.4f, 58.9f, -15.3f, 84.6f, -31.3f)
                curveToRelative(35f, 13.1f, 70.9f, 24.3f, 107f, 33.6f)
                curveToRelative(-9.3f, -36.5f, -20.4f, -74.5f, -33.5f, -109.8f)
                close()
                moveToRelative(29.7f, -145.5f)
                curveToRelative(-2.6f, -19.5f, -7.9f, -38.7f, -15.8f, -56.8f)
                curveToRelative(-137.9f, 45.8f, -246.4f, 156.6f, -291.3f, 295.1f)
                curveToRelative(18.1f, 7.6f, 37f, 12.5f, 56.6f, 15.2f)
                curveToRelative(46.3f, -114.1f, 136.8f, -206.8f, 250.5f, -253.5f)
                close()
            }
        }.build()
        return _Forumbee!!
    }

@Suppress("ObjectPropertyName")
private var _Forumbee: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Stackpath: ImageVector
    get() {
        if (_Stackpath != null) {
            return _Stackpath!!
        }
        _Stackpath = ImageVector.Builder(
            name = "Stackpath",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244.6f, 232.4f)
                curveToRelative(0f, 8.5f, -4.3f, 20.5f, -21.3f, 20.5f)
                lineToRelative(-19.6f, 0f)
                lineToRelative(0f, -41.5f)
                lineToRelative(19.6f, 0f)
                curveToRelative(17.1f, 0f, 21.3f, 12.4f, 21.3f, 21f)
                close()
                moveTo(448f, 32f)
                lineToRelative(0f, 448f)
                lineToRelative(-448f, 0f)
                lineToRelative(0f, -448f)
                lineToRelative(448f, 0f)
                close()
                moveTo(151.3f, 287.8f)
                curveToRelative(0f, -21.2f, -12.1f, -34.5f, -46.7f, -44.8f)
                curveToRelative(-20.6f, -7.4f, -26f, -10.9f, -26f, -18.6f)
                reflectiveCurveToRelative(7f, -14.6f, 20.4f, -14.6f)
                curveToRelative(14.1f, 0f, 20.8f, 8.4f, 20.8f, 18.4f)
                lineToRelative(30.7f, 0f)
                lineToRelative(0.2f, -0.6f)
                curveToRelative(0.5f, -19.6f, -15.1f, -41.6f, -51.1f, -41.6f)
                curveToRelative(-23.4f, 0f, -52.6f, 10.8f, -52.6f, 38.3f)
                curveToRelative(0f, 19.4f, 9.2f, 31.3f, 50.7f, 44.4f)
                curveToRelative(17.3f, 6.2f, 21.9f, 10.4f, 21.9f, 19.5f)
                curveToRelative(0f, 15.2f, -19.1f, 14.2f, -19.5f, 14.2f)
                curveToRelative(-20.4f, 0f, -25.7f, -9.1f, -25.7f, -21.9f)
                lineToRelative(-30.8f, 0f)
                lineToRelative(-0.2f, 0.6f)
                curveToRelative(-0.7f, 31.3f, 28.4f, 45.2f, 56.6f, 45.2f)
                curveToRelative(30f, 0f, 51.1f, -13.6f, 51.1f, -38.3f)
                close()
                moveToRelative(125.4f, -55.6f)
                curveToRelative(0f, -25.3f, -18.4f, -45.5f, -53.4f, -45.5f)
                lineToRelative(-51.8f, 0f)
                lineToRelative(0f, 138.2f)
                lineToRelative(32.2f, 0f)
                lineToRelative(0f, -47.4f)
                lineToRelative(19.6f, 0f)
                curveToRelative(30.3f, 0f, 53.4f, -16f, 53.4f, -45.4f)
                close()
                moveTo(297.9f, 325f)
                lineToRelative(49.1f, -138.2f)
                lineToRelative(-31.1f, 0f)
                lineToRelative(-47.9f, 138.2f)
                lineToRelative(29.9f, 0f)
                close()
                moveTo(404.5f, 186.8f)
                lineToRelative(-31.1f, 0f)
                lineToRelative(-47.9f, 138.2f)
                lineToRelative(29.9f, 0f)
                lineToRelative(49.1f, -138.2f)
                close()
            }
        }.build()
        return _Stackpath!!
    }

@Suppress("ObjectPropertyName")
private var _Stackpath: ImageVector? = null

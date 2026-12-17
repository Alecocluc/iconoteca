package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Artstation: ImageVector
    get() {
        if (_Artstation != null) {
            return _Artstation!!
        }
        _Artstation = ImageVector.Builder(
            name = "Artstation",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.1f, 377.4f)
                lineToRelative(43f, 74.3f)
                curveToRelative(4.3f, 8.5f, 10.8f, 15.7f, 18.9f, 20.7f)
                reflectiveCurveToRelative(17.4f, 7.6f, 27f, 7.6f)
                lineToRelative(285.4f, 0f)
                lineToRelative(-59.2f, -102.6f)
                lineToRelative(-315.1f, 0f)
                close()
                moveTo(501.9f, 350f)
                lineTo(335.7f, 59.3f)
                curveToRelative(-4.4f, -8.2f, -10.9f, -15.1f, -18.9f, -20f)
                reflectiveCurveTo(299.7f, 32f, 290.4f, 32f)
                lineToRelative(-88.4f, 0f)
                lineToRelative(257.3f, 447.6f)
                lineToRelative(40.7f, -70.5f)
                curveToRelative(1.9f, -3.2f, 21f, -29.7f, 2f, -59.1f)
                close()
                moveTo(275.2f, 304.5f)
                lineToRelative(-115.5f, -200f)
                lineToRelative(-115.5f, 200f)
                lineToRelative(231f, 0f)
                close()
            }
        }.build()
        return _Artstation!!
    }

@Suppress("ObjectPropertyName")
private var _Artstation: ImageVector? = null

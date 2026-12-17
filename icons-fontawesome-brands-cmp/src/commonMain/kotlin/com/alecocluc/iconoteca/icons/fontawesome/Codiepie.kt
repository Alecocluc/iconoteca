package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Codiepie: ImageVector
    get() {
        if (_Codiepie != null) {
            return _Codiepie!!
        }
        _Codiepie = ImageVector.Builder(
            name = "Codiepie",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(442.5f, 202.9f)
                curveToRelative(30.7f, 0f, 33.5f, 53.1f, -0.3f, 53.1f)
                lineToRelative(-10.8f, 0f)
                lineToRelative(0f, 44.3f)
                lineToRelative(-26.6f, 0f)
                lineToRelative(0f, -97.4f)
                lineToRelative(37.7f, 0f)
                close()
                moveTo(492f, 352.6f)
                curveTo(449.9f, 444.5f, 370.4f, 504f, 268f, 504f)
                curveTo(131f, 504f, 20f, 393f, 20f, 256f)
                reflectiveCurveTo(131f, 8f, 268f, 8f)
                curveToRelative(97.4f, 0f, 172.8f, 53.7f, 218.2f, 138.4f)
                lineTo(300.2f, 255.2f)
                lineTo(492f, 352.6f)
                close()
                moveToRelative(-38.5f, 12.5f)
                lineToRelative(-60.3f, -30.7f)
                curveToRelative(-27.1f, 44.3f, -70.4f, 71.4f, -122.4f, 71.4f)
                curveToRelative(-82.5f, 0f, -149.2f, -66.7f, -149.2f, -148.9f)
                curveToRelative(0f, -82.5f, 66.7f, -149.2f, 149.2f, -149.2f)
                curveToRelative(48.4f, 0f, 88.9f, 23.5f, 116.9f, 63.4f)
                lineToRelative(59.5f, -34.6f)
                curveTo(406.5f, 73.9f, 342.5f, 36.5f, 268f, 36.5f)
                curveTo(146.8f, 36.5f, 48.5f, 134.8f, 48.5f, 256f)
                reflectiveCurveTo(146.8f, 475.5f, 268f, 475.5f)
                curveToRelative(78.6f, 0f, 146.5f, -42.1f, 185.5f, -110.4f)
                close()
            }
        }.build()
        return _Codiepie!!
    }

@Suppress("ObjectPropertyName")
private var _Codiepie: ImageVector? = null

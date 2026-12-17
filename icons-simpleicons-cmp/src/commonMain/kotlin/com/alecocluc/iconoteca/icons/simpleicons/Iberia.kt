package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Iberia: ImageVector
    get() {
        if (_Iberia != null) {
            return _Iberia!!
        }
        _Iberia = ImageVector.Builder(
            name = "Iberia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.356f, 11.563f)
                curveToRelative(4.53f, -3.254f, 9.047f, -5.217f, 13.547f, -5.723f)
                lineTo(24f, 2.978f)
                curveToRelative(-6.662f, 0f, -7.57f, 1.457f, -9.873f, 3.752f)
                moveTo(0f, 21.021f)
                curveToRelative(14.719f, 0f, 18.189f, -3.46f, 20.213f, -8.17f)
                lineToRelative(1.7f, -4.434f)
                curveToRelative(-4.958f, 0.143f, -12.441f, 3.066f, -17.673f, 8.324f)
            }
        }.build()
        return _Iberia!!
    }

@Suppress("ObjectPropertyName")
private var _Iberia: ImageVector? = null

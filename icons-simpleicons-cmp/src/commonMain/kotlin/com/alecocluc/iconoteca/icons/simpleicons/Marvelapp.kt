package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Marvelapp: ImageVector
    get() {
        if (_Marvelapp != null) {
            return _Marvelapp!!
        }
        _Marvelapp = ImageVector.Builder(
            name = "Marvelapp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.339f, 8.13f)
                curveToRelative(1.373f, 0f, -1.162f, 7.076f, -0.845f, 10.138f)
                curveToRelative(0.317f, 3.063f, 3.696f, 2.218f, 3.485f, 0.423f)
                curveToRelative(-0.423f, -3.063f, 1.69f, -12.672f, 3.696f, -12.672f)
                curveToRelative(1.478f, 0f, -1.69f, 6.547f, -1.056f, 10.665f)
                curveToRelative(0.422f, 2.64f, 4.012f, 1.901f, 3.59f, 0.106f)
                curveToRelative(-1.162f, -5.386f, 2.64f, -10.56f, 2.112f, -14.361f)
                curveTo(21.11f, 0.845f, 20.159f, 0f, 19.209f, 0f)
                curveToRelative(-3.379f, 0f, -6.125f, 6.97f, -6.125f, 6.97f)
                reflectiveCurveToRelative(0.423f, -3.908f, -2.428f, -4.119f)
                curveTo(6.643f, 2.64f, 2.525f, 12.777f, 2.63f, 21.964f)
                curveToRelative(0.106f, 2.957f, 3.696f, 2.429f, 3.485f, 0.106f)
                curveToRelative(-0.211f, -4.12f, 2.112f, -13.94f, 4.225f, -13.94f)
                close()
            }
        }.build()
        return _Marvelapp!!
    }

@Suppress("ObjectPropertyName")
private var _Marvelapp: ImageVector? = null

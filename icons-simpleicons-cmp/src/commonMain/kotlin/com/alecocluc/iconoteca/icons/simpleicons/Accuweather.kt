package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Accuweather: ImageVector
    get() {
        if (_Accuweather != null) {
            return _Accuweather!!
        }
        _Accuweather = ImageVector.Builder(
            name = "Accuweather",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.74f, 6.772f)
                arcToRelative(7.436f, 7.436f, 0f, false, true, 10.519f, 0f)
                arcToRelative(7.432f, 7.432f, 0f, false, true, 0f, 10.515f)
                arcToRelative(7.436f, 7.436f, 0f, false, true, -10.52f, 0f)
                curveToRelative(-2.904f, -2.905f, -2.904f, -7.64f, 0f, -10.515f)
                moveTo(12f, 20.337f)
                curveToRelative(-4.59f, 0f, -8.338f, -3.747f, -8.338f, -8.337f)
                reflectiveCurveToRelative(3.748f, -8.308f, 8.338f, -8.308f)
                curveToRelative(4.591f, 0f, 8.31f, 3.748f, 8.31f, 8.308f)
                curveToRelative(0f, 4.619f, -3.719f, 8.337f, -8.31f, 8.337f)
                close()
                moveToRelative(12f, -8.366f)
                lineTo(21.27f, 9.5f)
                lineToRelative(1.103f, -3.514f)
                lineToRelative(-3.603f, -0.784f)
                lineToRelative(-0.784f, -3.602f)
                lineToRelative(-3.515f, 1.133f)
                lineTo(11.97f, 0.004f)
                lineToRelative(-2.47f, 2.73f)
                lineTo(5.986f, 1.63f)
                lineTo(5.2f, 5.231f)
                lineToRelative(-3.602f, 0.785f)
                lineToRelative(1.133f, 3.515f)
                lineTo(0f, 12.03f)
                lineToRelative(2.732f, 2.47f)
                lineToRelative(-1.105f, 3.514f)
                lineToRelative(3.603f, 0.784f)
                lineToRelative(0.784f, 3.603f)
                lineToRelative(3.516f, -1.134f)
                lineToRelative(2.5f, 2.731f)
                lineToRelative(2.468f, -2.73f)
                lineToRelative(3.516f, 1.103f)
                lineToRelative(0.785f, -3.602f)
                lineToRelative(3.603f, -0.813f)
                lineToRelative(-1.134f, -3.515f)
                lineTo(24f, 11.97f)
                close()
            }
        }.build()
        return _Accuweather!!
    }

@Suppress("ObjectPropertyName")
private var _Accuweather: ImageVector? = null

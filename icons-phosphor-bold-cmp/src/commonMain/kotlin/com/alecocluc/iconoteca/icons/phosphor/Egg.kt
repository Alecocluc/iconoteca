package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Egg: ImageVector
    get() {
        if (_Egg != null) {
            return _Egg!!
        }
        _Egg = ImageVector.Builder(
            name = "Egg",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 57.34f)
                curveTo(171.06f, 29f, 147.88f, 12f, 128f, 12f)
                reflectiveCurveTo(84.94f, 29f, 66f, 57.34f)
                curveTo(46.94f, 86f, 36f, 120.46f, 36f, 152f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 120.46f, 209.06f, 86f, 190f, 57.34f)
                close()
                moveTo(128f, 220f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, -68f)
                curveToRelative(0f, -61.12f, 46.19f, -116f, 68f, -116f)
                reflectiveCurveToRelative(68f, 54.88f, 68f, 116f)
                arcTo(68.07f, 68.07f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _Egg!!
    }

@Suppress("ObjectPropertyName")
private var _Egg: ImageVector? = null

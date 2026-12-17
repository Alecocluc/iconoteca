package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BracketsRound: ImageVector
    get() {
        if (_BracketsRound != null) {
            return _BracketsRound!!
        }
        _BracketsRound = ImageVector.Builder(
            name = "BracketsRound",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(55f, 62.67f)
                curveTo(46.34f, 74.93f, 36f, 96.22f, 36f, 128f)
                reflectiveCurveToRelative(10.34f, 53.07f, 19f, 65.33f)
                curveToRelative(9.41f, 13.3f, 19f, 19.19f, 19.06f, 19.24f)
                arcTo(4f, 4f, 0f, false, true, 72f, 220f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, -0.57f)
                curveTo(68.23f, 218.4f, 28f, 193.51f, 28f, 128f)
                reflectiveCurveTo(68.23f, 37.6f, 69.94f, 36.57f)
                arcToRelative(4f, 4f, 0f, false, true, 4.13f, 6.86f)
                curveTo(74f, 43.48f, 64.42f, 49.37f, 55f, 62.67f)
                close()
                moveToRelative(131.05f, -26.1f)
                arcToRelative(4f, 4f, 0f, false, false, -4.13f, 6.86f)
                curveToRelative(0.1f, 0f, 9.65f, 5.94f, 19.06f, 19.24f)
                curveToRelative(8.67f, 12.26f, 19f, 33.55f, 19f, 65.33f)
                reflectiveCurveToRelative(-10.34f, 53.07f, -19f, 65.33f)
                curveToRelative(-9.41f, 13.3f, -19f, 19.19f, -19.05f, 19.24f)
                arcToRelative(4f, 4f, 0f, false, false, 4.12f, 6.86f)
                curveToRelative(1.71f, -1f, 41.94f, -25.92f, 41.94f, -91.43f)
                reflectiveCurveTo(187.77f, 37.6f, 186.06f, 36.57f)
                close()
            }
        }.build()
        return _BracketsRound!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsRound: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleZero: ImageVector
    get() {
        if (_NumberCircleZero != null) {
            return _NumberCircleZero!!
        }
        _NumberCircleZero = ImageVector.Builder(
            name = "NumberCircleZero",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(0f, -144f)
                curveToRelative(-13.52f, 0f, -24.69f, 6.12f, -32.29f, 17.71f)
                curveTo(89.45f, 101.24f, 86f, 114.13f, 86f, 128f)
                reflectiveCurveToRelative(3.45f, 26.76f, 9.7f, 36.29f)
                curveTo(103.31f, 175.88f, 114.47f, 182f, 128f, 182f)
                reflectiveCurveToRelative(24.69f, -6.12f, 32.29f, -17.71f)
                curveToRelative(6.26f, -9.53f, 9.71f, -22.42f, 9.71f, -36.29f)
                reflectiveCurveToRelative(-3.45f, -26.76f, -9.7f, -36.29f)
                curveTo(152.69f, 80.12f, 141.52f, 74f, 128f, 74f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-20.72f, 0f, -30f, -21.09f, -30f, -42f)
                reflectiveCurveToRelative(9.28f, -42f, 30f, -42f)
                reflectiveCurveToRelative(30f, 21.09f, 30f, 42f)
                reflectiveCurveTo(148.72f, 170f, 128f, 170f)
                close()
            }
        }.build()
        return _NumberCircleZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleZero: ImageVector? = null

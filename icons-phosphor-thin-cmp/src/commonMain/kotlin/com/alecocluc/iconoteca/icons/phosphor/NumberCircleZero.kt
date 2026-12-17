package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleZero: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(0f, -144f)
                curveToRelative(-12.82f, 0f, -23.41f, 5.81f, -30.62f, 16.8f)
                curveTo(91.33f, 102f, 88f, 114.52f, 88f, 128f)
                reflectiveCurveToRelative(3.33f, 26f, 9.38f, 35.2f)
                curveToRelative(7.21f, 11f, 17.8f, 16.8f, 30.62f, 16.8f)
                reflectiveCurveToRelative(23.41f, -5.81f, 30.62f, -16.8f)
                curveToRelative(6f, -9.22f, 9.38f, -21.72f, 9.38f, -35.2f)
                reflectiveCurveToRelative(-3.33f, -26f, -9.38f, -35.19f)
                curveTo(151.41f, 81.81f, 140.82f, 76f, 128f, 76f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-22.11f, 0f, -32f, -22.1f, -32f, -44f)
                reflectiveCurveToRelative(9.89f, -44f, 32f, -44f)
                reflectiveCurveToRelative(32f, 22.1f, 32f, 44f)
                reflectiveCurveTo(150.11f, 172f, 128f, 172f)
                close()
            }
        }.build()
        return _NumberCircleZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleZero: ImageVector? = null

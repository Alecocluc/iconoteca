package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberZero: ImageVector
    get() {
        if (_NumberZero != null) {
            return _NumberZero!!
        }
        _NumberZero = ImageVector.Builder(
            name = "NumberZero",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(181.56f, 64.28f)
                curveTo(169f, 44.47f, 150.43f, 34f, 128f, 34f)
                reflectiveCurveTo(87.05f, 44.47f, 74.44f, 64.28f)
                curveTo(63.84f, 80.94f, 58f, 103.57f, 58f, 128f)
                reflectiveCurveToRelative(5.84f, 47.06f, 16.44f, 63.72f)
                curveTo(87.05f, 211.53f, 105.57f, 222f, 128f, 222f)
                reflectiveCurveToRelative(40.95f, -10.47f, 53.56f, -30.28f)
                curveTo(192.16f, 175.06f, 198f, 152.43f, 198f, 128f)
                reflectiveCurveTo(192.16f, 80.94f, 181.56f, 64.28f)
                close()
                moveTo(128f, 210f)
                curveToRelative(-40.07f, 0f, -58f, -41.18f, -58f, -82f)
                reflectiveCurveToRelative(17.93f, -82f, 58f, -82f)
                reflectiveCurveToRelative(58f, 41.18f, 58f, 82f)
                reflectiveCurveTo(168.07f, 210f, 128f, 210f)
                close()
            }
        }.build()
        return _NumberZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberZero: ImageVector? = null

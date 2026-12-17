package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BracketsRound: ImageVector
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
                moveTo(56.52f, 64f)
                curveTo(44.23f, 81.46f, 38f, 103f, 38f, 128f)
                reflectiveCurveToRelative(6.23f, 46.54f, 18.52f, 64f)
                curveToRelative(9.17f, 13f, 18.49f, 18.81f, 18.59f, 18.87f)
                arcToRelative(6f, 6f, 0f, false, true, -6.2f, 10.27f)
                curveTo(67.16f, 220.09f, 26f, 194.63f, 26f, 128f)
                reflectiveCurveTo(67.16f, 35.91f, 68.91f, 34.86f)
                arcToRelative(6f, 6f, 0f, false, true, 6.2f, 10.27f)
                curveTo(75f, 45.19f, 65.69f, 51f, 56.52f, 64f)
                close()
                moveTo(187.09f, 34.86f)
                arcToRelative(6f, 6f, 0f, false, false, -6.2f, 10.27f)
                curveToRelative(0.1f, 0.06f, 9.42f, 5.84f, 18.59f, 18.87f)
                curveTo(211.77f, 81.46f, 218f, 103f, 218f, 128f)
                reflectiveCurveToRelative(-6.23f, 46.54f, -18.52f, 64f)
                curveToRelative(-9.17f, 13f, -18.49f, 18.81f, -18.57f, 18.85f)
                arcToRelative(6f, 6f, 0f, true, false, 6.18f, 10.29f)
                curveToRelative(1.75f, -1f, 42.91f, -26.51f, 42.91f, -93.14f)
                reflectiveCurveTo(188.84f, 35.91f, 187.09f, 34.86f)
                close()
            }
        }.build()
        return _BracketsRound!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsRound: ImageVector? = null

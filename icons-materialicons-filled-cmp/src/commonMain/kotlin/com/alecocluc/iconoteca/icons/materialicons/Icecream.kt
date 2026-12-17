package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Icecream: ImageVector
    get() {
        if (_Icecream != null) {
            return _Icecream!!
        }
        _Icecream = ImageVector.Builder(
            name = "Icecream",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.79f, 12.4f)
                lineToRelative(3.26f, 6.22f)
                lineToRelative(3.17f, -6.21f)
                curveToRelative(-0.11f, -0.08f, -0.21f, -0.16f, -0.3f, -0.25f)
                curveToRelative(-0.84f, 0.53f, -1.85f, 0.84f, -2.92f, 0.84f)
                reflectiveCurveToRelative(-2.08f, -0.31f, -2.92f, -0.84f)
                curveToRelative(-0.09f, 0.09f, -0.19f, 0.17f, -0.29f, 0.24f)
                close()
                moveToRelative(-1.96f, 0.59f)
                arcTo(2.995f, 2.995f, 0f, false, true, 4f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, 2.52f, -2.96f)
                curveTo(6.75f, 4.22f, 9.12f, 2f, 12f, 2f)
                reflectiveCurveToRelative(5.25f, 2.22f, 5.48f, 5.04f)
                arcTo(3f, 3f, 0f, false, true, 20f, 10f)
                curveToRelative(0f, 1.59f, -1.24f, 2.9f, -2.81f, 2.99f)
                lineTo(12.07f, 23f)
                lineTo(6.83f, 12.99f)
                close()
            }
        }.build()
        return _Icecream!!
    }

@Suppress("ObjectPropertyName")
private var _Icecream: ImageVector? = null

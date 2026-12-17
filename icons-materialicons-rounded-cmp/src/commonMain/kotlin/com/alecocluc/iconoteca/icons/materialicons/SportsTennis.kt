package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsTennis: ImageVector
    get() {
        if (_SportsTennis != null) {
            return _SportsTennis!!
        }
        _SportsTennis = ImageVector.Builder(
            name = "SportsTennis",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.52f, 2.49f)
                curveTo(17.18f, 0.15f, 12.9f, 0.62f, 9.97f, 3.55f)
                curveToRelative(-1.6f, 1.6f, -2.52f, 3.87f, -2.54f, 5.46f)
                curveToRelative(-0.02f, 1.58f, 0.26f, 3.89f, -1.35f, 5.5f)
                lineToRelative(-3.54f, 3.53f)
                curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0f, 1.42f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0f)
                lineToRelative(3.53f, -3.54f)
                curveToRelative(1.61f, -1.61f, 3.92f, -1.33f, 5.5f, -1.35f)
                reflectiveCurveToRelative(3.86f, -0.94f, 5.46f, -2.54f)
                curveToRelative(2.93f, -2.92f, 3.41f, -7.2f, 1.07f, -9.54f)
                close()
                moveToRelative(-9.2f, 9.19f)
                curveToRelative(-1.53f, -1.53f, -1.05f, -4.61f, 1.06f, -6.72f)
                reflectiveCurveToRelative(5.18f, -2.59f, 6.72f, -1.06f)
                curveToRelative(1.53f, 1.53f, 1.05f, 4.61f, -1.06f, 6.72f)
                reflectiveCurveToRelative(-5.18f, 2.59f, -6.72f, 1.06f)
                close()
                moveTo(18f, 17f)
                curveToRelative(0.53f, 0f, 1.04f, 0.21f, 1.41f, 0.59f)
                curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0f, 2.83f)
                curveToRelative(-0.37f, 0.37f, -0.88f, 0.58f, -1.41f, 0.58f)
                reflectiveCurveToRelative(-1.04f, -0.21f, -1.41f, -0.59f)
                curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0f, -2.83f)
                curveToRelative(0.37f, -0.37f, 0.88f, -0.58f, 1.41f, -0.58f)
                moveToRelative(0f, -2f)
                arcToRelative(3.998f, 3.998f, 0f, false, false, -2.83f, 6.83f)
                curveToRelative(0.78f, 0.78f, 1.81f, 1.17f, 2.83f, 1.17f)
                arcToRelative(3.998f, 3.998f, 0f, false, false, 2.83f, -6.83f)
                arcTo(3.998f, 3.998f, 0f, false, false, 18f, 15f)
                close()
            }
        }.build()
        return _SportsTennis!!
    }

@Suppress("ObjectPropertyName")
private var _SportsTennis: ImageVector? = null

package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Solid.InformationCircle: ImageVector
    get() {
        if (_InformationCircle != null) {
            return _InformationCircle!!
        }
        _InformationCircle = ImageVector.Builder(
            name = "InformationCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.25f, 12f)
                curveToRelative(0f, -5.385f, 4.365f, -9.75f, 9.75f, -9.75f)
                reflectiveCurveToRelative(9.75f, 4.365f, 9.75f, 9.75f)
                reflectiveCurveToRelative(-4.365f, 9.75f, -9.75f, 9.75f)
                reflectiveCurveTo(2.25f, 17.385f, 2.25f, 12f)
                close()
                moveToRelative(8.706f, -1.442f)
                curveToRelative(1.146f, -0.573f, 2.437f, 0.463f, 2.126f, 1.706f)
                lineToRelative(-0.709f, 2.836f)
                lineToRelative(0.042f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.67f, 1.34f)
                lineToRelative(-0.04f, 0.022f)
                curveToRelative(-1.147f, 0.573f, -2.438f, -0.463f, -2.127f, -1.706f)
                lineToRelative(0.71f, -2.836f)
                lineToRelative(-0.042f, 0.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.671f, -1.34f)
                lineToRelative(0.041f, -0.022f)
                close()
                moveTo(12f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _InformationCircle!!
    }

@Suppress("ObjectPropertyName")
private var _InformationCircle: ImageVector? = null

package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kuula: ImageVector
    get() {
        if (_Kuula != null) {
            return _Kuula!!
        }
        _Kuula = ImageVector.Builder(
            name = "Kuula",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.388f, 0f, 0f, 5.388f, 0f, 12f)
                reflectiveCurveToRelative(5.388f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.388f, 12f, -12f)
                reflectiveCurveTo(18.612f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 2.547f)
                arcTo(9.433f, 9.433f, 0f, false, true, 21.453f, 12f)
                arcTo(9.433f, 9.433f, 0f, false, true, 12f, 21.453f)
                arcTo(9.433f, 9.433f, 0f, false, true, 2.547f, 12f)
                arcTo(9.433f, 9.433f, 0f, false, true, 12f, 2.547f)
                close()
                moveToRelative(-0.606f, 5.366f)
                lineToRelative(4.372f, -0.693f)
                lineToRelative(2.01f, 3.944f)
                lineToRelative(-3.13f, 3.13f)
                lineToRelative(-3.944f, -2.01f)
                close()
            }
        }.build()
        return _Kuula!!
    }

@Suppress("ObjectPropertyName")
private var _Kuula: ImageVector? = null

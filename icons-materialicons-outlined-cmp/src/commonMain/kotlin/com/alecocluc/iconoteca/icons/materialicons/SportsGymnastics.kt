package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SportsGymnastics: ImageVector
    get() {
        if (_SportsGymnastics != null) {
            return _SportsGymnastics!!
        }
        _SportsGymnastics = ImageVector.Builder(
            name = "SportsGymnastics",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveTo(1f, 9f)
                horizontalLineToRelative(6f)
                lineToRelative(7f, -5f)
                lineToRelative(1.31f, 1.52f)
                lineToRelative(-4.17f, 2.98f)
                horizontalLineTo(14f)
                lineTo(21.8f, 4f)
                lineTo(23f, 5.4f)
                lineTo(14.5f, 12f)
                lineTo(14f, 22f)
                horizontalLineToRelative(-2f)
                lineToRelative(-0.5f, -10f)
                lineTo(8f, 11f)
                horizontalLineTo(1f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _SportsGymnastics!!
    }

@Suppress("ObjectPropertyName")
private var _SportsGymnastics: ImageVector? = null

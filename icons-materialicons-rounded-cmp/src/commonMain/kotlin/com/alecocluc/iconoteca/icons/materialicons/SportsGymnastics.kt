package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsGymnastics: ImageVector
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
                moveToRelative(9f, 16f)
                curveToRelative(-0.56f, 0f, -1.02f, -0.44f, -1.05f, -1f)
                lineToRelative(-0.45f, -9f)
                lineTo(8f, 11f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(5f)
                lineToRelative(6.26f, -4.47f)
                curveToRelative(0.42f, -0.3f, 1f, -0.23f, 1.34f, 0.16f)
                curveToRelative(0.38f, 0.45f, 0.3f, 1.12f, -0.18f, 1.46f)
                lineTo(11.14f, 8.5f)
                horizontalLineTo(14f)
                lineToRelative(7.09f, -4.09f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, 1.1f, 1.62f)
                lineTo(14.5f, 12f)
                lineToRelative(-0.45f, 9f)
                curveToRelative(-0.03f, 0.56f, -0.49f, 1f, -1.05f, 1f)
                close()
            }
        }.build()
        return _SportsGymnastics!!
    }

@Suppress("ObjectPropertyName")
private var _SportsGymnastics: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.DonutLarge: ImageVector
    get() {
        if (_DonutLarge != null) {
            return _DonutLarge!!
        }
        _DonutLarge = ImageVector.Builder(
            name = "DonutLarge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 5.08f)
                verticalLineTo(2f)
                curveToRelative(-5f, 0.5f, -9f, 4.81f, -9f, 10f)
                reflectiveCurveToRelative(4f, 9.5f, 9f, 10f)
                verticalLineToRelative(-3.08f)
                curveToRelative(-3f, -0.48f, -6f, -3.4f, -6f, -6.92f)
                reflectiveCurveToRelative(3f, -6.44f, 6f, -6.92f)
                close()
                moveTo(18.97f, 11f)
                horizontalLineTo(22f)
                curveToRelative(-0.47f, -5f, -4f, -8.53f, -9f, -9f)
                verticalLineToRelative(3.08f)
                curveTo(16f, 5.51f, 18.54f, 8f, 18.97f, 11f)
                close()
                moveTo(13f, 18.92f)
                verticalLineTo(22f)
                curveToRelative(5f, -0.47f, 8.53f, -4f, 9f, -9f)
                horizontalLineToRelative(-3.03f)
                curveToRelative(-0.43f, 3f, -2.97f, 5.49f, -5.97f, 5.92f)
                close()
            }
        }.build()
        return _DonutLarge!!
    }

@Suppress("ObjectPropertyName")
private var _DonutLarge: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Lightbulb: ImageVector
    get() {
        if (_Lightbulb != null) {
            return _Lightbulb!!
        }
        _Lightbulb = ImageVector.Builder(
            name = "Lightbulb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, -5.5f, 5.5f)
                curveToRelative(0f, 2.47f, 1.49f, 3.89f, 2.35f, 4.5f)
                horizontalLineToRelative(6.3f)
                curveToRelative(0.86f, -0.61f, 2.35f, -2.03f, 2.35f, -4.5f)
                curveTo(17.5f, 6.47f, 15.03f, 4f, 12f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                horizontalLineToRelative(-4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(-4f, -5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(4f, -15f)
                curveTo(7.86f, 2f, 4.5f, 5.36f, 4.5f, 9.5f)
                curveToRelative(0f, 3.82f, 2.66f, 5.86f, 3.77f, 6.5f)
                horizontalLineToRelative(7.46f)
                curveToRelative(1.11f, -0.64f, 3.77f, -2.68f, 3.77f, -6.5f)
                curveTo(19.5f, 5.36f, 16.14f, 2f, 12f, 2f)
                close()
                moveToRelative(3.15f, 12f)
                horizontalLineToRelative(-6.3f)
                curveToRelative(-0.86f, -0.61f, -2.35f, -2.03f, -2.35f, -4.5f)
                curveTo(6.5f, 6.47f, 8.97f, 4f, 12f, 4f)
                reflectiveCurveToRelative(5.5f, 2.47f, 5.5f, 5.5f)
                curveToRelative(0f, 2.47f, -1.49f, 3.89f, -2.35f, 4.5f)
                close()
            }
        }.build()
        return _Lightbulb!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb: ImageVector? = null

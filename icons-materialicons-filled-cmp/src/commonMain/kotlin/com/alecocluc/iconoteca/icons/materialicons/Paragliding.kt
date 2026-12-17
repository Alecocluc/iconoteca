package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Paragliding: ImageVector
    get() {
        if (_Paragliding != null) {
            return _Paragliding!!
        }
        _Paragliding = ImageVector.Builder(
            name = "Paragliding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 17f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(-3.48f, 0.94f)
                curveTo(8.04f, 17.55f, 7f, 16.76f, 7f, 14f)
                horizontalLineTo(5f)
                curveToRelative(0f, 2.7f, 0.93f, 4.41f, 2.3f, 5.5f)
                curveToRelative(0.5f, 0.4f, 1.1f, 0.7f, 1.7f, 0.9f)
                verticalLineTo(24f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-3.6f)
                curveToRelative(0.6f, -0.2f, 1.2f, -0.5f, 1.7f, -0.9f)
                curveToRelative(1.37f, -1.09f, 2.3f, -2.8f, 2.3f, -5.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 2.76f, -1.04f, 3.55f, -1.52f, 3.94f)
                curveTo(14.68f, 18.54f, 14f, 19f, 12f, 19f)
                reflectiveCurveToRelative(-2.68f, -0.46f, -3.48f, -1.06f)
                close()
                moveTo(12f, 0f)
                curveTo(5.92f, 0f, 1f, 1.9f, 1f, 4.25f)
                verticalLineToRelative(3.49f)
                curveToRelative(0f, 0.81f, 0.88f, 1.26f, 1.56f, 0.83f)
                curveToRelative(0.14f, -0.09f, 0.28f, -0.18f, 0.44f, -0.26f)
                lineTo(5f, 13f)
                horizontalLineToRelative(2f)
                lineToRelative(1.5f, -6.28f)
                arcToRelative(27.852f, 27.852f, 0f, false, true, 7f, 0f)
                lineTo(17f, 13f)
                horizontalLineToRelative(2f)
                lineToRelative(2f, -4.69f)
                curveToRelative(0.16f, 0.09f, 0.3f, 0.17f, 0.44f, 0.26f)
                curveToRelative(0.68f, 0.43f, 1.56f, -0.02f, 1.56f, -0.83f)
                verticalLineTo(4.25f)
                curveTo(23f, 1.9f, 18.08f, 0f, 12f, 0f)
                close()
                moveTo(5.88f, 11.24f)
                lineTo(4.37f, 7.69f)
                curveToRelative(0.75f, -0.28f, 1.6f, -0.52f, 2.53f, -0.71f)
                lineToRelative(-1.02f, 4.26f)
                close()
                moveToRelative(12.24f, 0f)
                lineTo(17.1f, 6.98f)
                curveToRelative(0.93f, 0.19f, 1.78f, 0.43f, 2.53f, 0.71f)
                lineToRelative(-1.51f, 3.55f)
                close()
            }
        }.build()
        return _Paragliding!!
    }

@Suppress("ObjectPropertyName")
private var _Paragliding: ImageVector? = null

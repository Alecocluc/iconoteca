package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RiceBowl: ImageVector
    get() {
        if (_RiceBowl != null) {
            return _RiceBowl!!
        }
        _RiceBowl = ImageVector.Builder(
            name = "RiceBowl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                curveToRelative(0f, -5.48f, -4.4f, -9.93f, -9.86f, -10f)
                curveToRelative(-3.62f, -0.05f, -6.85f, 2.03f, -8.71f, 5.14f)
                curveTo(0.1f, 12.69f, 2.98f, 18.27f, 8f, 20.25f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(3.53f, -1.39f, 6f, -4.56f, 6f, -8.25f)
                close()
                moveToRelative(-2f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(5.08f)
                curveToRelative(2.39f, 1.39f, 4f, 3.97f, 4f, 6.92f)
                close()
                moveToRelative(-6f, -7.74f)
                verticalLineTo(12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(4.26f)
                curveToRelative(0.64f, -0.16f, 1.31f, -0.26f, 2f, -0.26f)
                reflectiveCurveToRelative(1.36f, 0.1f, 2f, 0.26f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -2.95f, 1.61f, -5.53f, 4f, -6.92f)
                verticalLineTo(12f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _RiceBowl!!
    }

@Suppress("ObjectPropertyName")
private var _RiceBowl: ImageVector? = null

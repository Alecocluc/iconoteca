package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Database20: ImageVector
    get() {
        if (_Database20 != null) {
            return _Database20!!
        }
        _Database20 = ImageVector.Builder(
            name = "Database20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8f)
                curveToRelative(3.31f, 0f, 6f, -1.34f, 6f, -3f)
                reflectiveCurveToRelative(-2.69f, -3f, -6f, -3f)
                reflectiveCurveToRelative(-6f, 1.34f, -6f, 3f)
                reflectiveCurveToRelative(2.69f, 3f, 6f, 3f)
                close()
                moveToRelative(4.69f, 0.02f)
                curveToRelative(0.47f, -0.24f, 0.93f, -0.54f, 1.31f, -0.9f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.66f, -2.69f, 3f, -6f, 3f)
                reflectiveCurveToRelative(-6f, -1.34f, -6f, -3f)
                verticalLineTo(7.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 8.64f, 8.22f, 9f, 10f, 9f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
            }
        }.build()
        return _Database20!!
    }

@Suppress("ObjectPropertyName")
private var _Database20: ImageVector? = null

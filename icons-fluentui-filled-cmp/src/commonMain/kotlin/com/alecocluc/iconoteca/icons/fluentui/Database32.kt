package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Database32: ImageVector
    get() {
        if (_Database32 != null) {
            return _Database32!!
        }
        _Database32 = ImageVector.Builder(
            name = "Database32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 14f)
                curveToRelative(3.26f, 0f, 6.3f, -0.6f, 8.6f, -1.64f)
                curveToRelative(0.83f, -0.38f, 1.67f, -0.87f, 2.4f, -1.48f)
                verticalLineTo(25f)
                curveToRelative(0f, 2.76f, -4.92f, 5f, -11f, 5f)
                reflectiveCurveTo(5f, 27.76f, 5f, 25f)
                verticalLineTo(10.88f)
                curveToRelative(0.73f, 0.61f, 1.57f, 1.1f, 2.4f, 1.48f)
                arcTo(21.33f, 21.33f, 0f, false, false, 16f, 14f)
                close()
                moveTo(5f, 7f)
                curveToRelative(0f, -2.76f, 4.92f, -5f, 11f, -5f)
                reflectiveCurveToRelative(11f, 2.24f, 11f, 5f)
                reflectiveCurveToRelative(-4.92f, 5f, -11f, 5f)
                reflectiveCurveTo(5f, 9.76f, 5f, 7f)
                close()
            }
        }.build()
        return _Database32!!
    }

@Suppress("ObjectPropertyName")
private var _Database32: ImageVector? = null

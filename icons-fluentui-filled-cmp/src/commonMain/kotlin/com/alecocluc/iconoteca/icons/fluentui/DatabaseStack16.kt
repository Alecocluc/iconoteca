package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseStack16: ImageVector
    get() {
        if (_DatabaseStack16 != null) {
            return _DatabaseStack16!!
        }
        _DatabaseStack16 = ImageVector.Builder(
            name = "DatabaseStack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.49f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.36f, 2.29f, 2.5f, 5f, 2.5f)
                reflectiveCurveToRelative(5f, -1.14f, 5f, -2.5f)
                verticalLineTo(5.49f)
                curveTo(11.94f, 6.4f, 10.14f, 7f, 8f, 7f)
                reflectiveCurveToRelative(-3.94f, -0.59f, -5f, -1.51f)
                close()
                moveTo(8f, 6f)
                curveToRelative(2.76f, 0f, 5f, -1.12f, 5f, -2.5f)
                reflectiveCurveTo(10.76f, 1f, 8f, 1f)
                reflectiveCurveTo(3f, 2.12f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 6f, 8f, 6f)
                close()
                moveTo(3f, 9.96f)
                verticalLineToRelative(2.54f)
                curveTo(3f, 13.93f, 5.15f, 15f, 8f, 15f)
                reflectiveCurveToRelative(5f, -1.07f, 5f, -2.5f)
                verticalLineTo(9.96f)
                curveToRelative(-1.07f, 0.93f, -2.89f, 1.54f, -5f, 1.54f)
                reflectiveCurveToRelative(-3.93f, -0.6f, -5f, -1.54f)
                close()
            }
        }.build()
        return _DatabaseStack16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseStack16: ImageVector? = null

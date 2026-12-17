package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Database16: ImageVector
    get() {
        if (_Database16 != null) {
            return _Database16!!
        }
        _Database16 = ImageVector.Builder(
            name = "Database16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                curveTo(5.15f, 1f, 3f, 2.08f, 3f, 3.5f)
                verticalLineToRelative(9f)
                curveTo(3f, 13.93f, 5.15f, 15f, 8f, 15f)
                reflectiveCurveToRelative(5f, -1.07f, 5f, -2.5f)
                verticalLineToRelative(-9f)
                curveTo(13f, 2.08f, 10.85f, 1f, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(2.44f, 0f, 4f, 0.89f, 4f, 1.5f)
                reflectiveCurveTo(10.44f, 5f, 8f, 5f)
                reflectiveCurveToRelative(-4f, -0.89f, -4f, -1.5f)
                reflectiveCurveTo(5.56f, 2f, 8f, 2f)
                close()
                moveToRelative(0f, 12f)
                curveToRelative(-2.44f, 0f, -4f, -0.89f, -4f, -1.5f)
                verticalLineTo(5.02f)
                curveToRelative(1.21f, 0.7f, 2.6f, 1.04f, 4f, 0.98f)
                curveToRelative(1.4f, 0.06f, 2.79f, -0.28f, 4f, -0.98f)
                verticalLineToRelative(7.48f)
                curveToRelative(0f, 0.61f, -1.56f, 1.5f, -4f, 1.5f)
                close()
            }
        }.build()
        return _Database16!!
    }

@Suppress("ObjectPropertyName")
private var _Database16: ImageVector? = null

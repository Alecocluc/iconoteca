package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Database16: ImageVector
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
                moveTo(13f, 3.5f)
                curveTo(13f, 4.88f, 10.76f, 6f, 8f, 6f)
                reflectiveCurveTo(3f, 4.88f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 1f, 8f, 1f)
                reflectiveCurveToRelative(5f, 1.12f, 5f, 2.5f)
                close()
                moveToRelative(-10f, 9f)
                verticalLineTo(5.49f)
                curveTo(4.06f, 6.4f, 5.86f, 7f, 8f, 7f)
                reflectiveCurveToRelative(3.94f, -0.59f, 5f, -1.51f)
                verticalLineToRelative(7.01f)
                curveToRelative(0f, 1.43f, -2.15f, 2.5f, -5f, 2.5f)
                reflectiveCurveToRelative(-5f, -1.07f, -5f, -2.5f)
                close()
            }
        }.build()
        return _Database16!!
    }

@Suppress("ObjectPropertyName")
private var _Database16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseWindow20: ImageVector
    get() {
        if (_DatabaseWindow20 != null) {
            return _DatabaseWindow20!!
        }
        _DatabaseWindow20 = ImageVector.Builder(
            name = "DatabaseWindow20",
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
                verticalLineTo(9f)
                horizontalLineToRelative(-4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 11.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.16f, 0.01f, 0.31f, 0.04f, 0.46f)
                curveTo(6.18f, 17.73f, 4f, 16.5f, 4f, 15f)
                verticalLineTo(7.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 8.64f, 8.22f, 9f, 10f, 9f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
                moveTo(10f, 11.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _DatabaseWindow20!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseWindow20: ImageVector? = null

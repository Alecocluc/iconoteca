package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Database48: ImageVector
    get() {
        if (_Database48 != null) {
            return _Database48!!
        }
        _Database48 = ImageVector.Builder(
            name = "Database48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.05f, 6.09f)
                curveTo(15.92f, 4.78f, 19.79f, 4f, 24f, 4f)
                curveToRelative(4.21f, 0f, 8.08f, 0.78f, 10.95f, 2.09f)
                curveTo(37.71f, 7.35f, 40f, 9.35f, 40f, 12f)
                curveToRelative(0f, 2.65f, -2.3f, 4.65f, -5.05f, 5.91f)
                curveTo(32.08f, 19.22f, 28.21f, 20f, 24f, 20f)
                curveToRelative(-4.21f, 0f, -8.08f, -0.78f, -10.95f, -2.09f)
                curveTo(10.29f, 16.65f, 8f, 14.65f, 8f, 12f)
                curveToRelative(0f, -2.65f, 2.3f, -4.65f, 5.05f, -5.91f)
                close()
                moveTo(8f, 17.52f)
                arcToRelative(14.39f, 14.39f, 0f, false, false, 4.01f, 2.66f)
                curveToRelative(3.26f, 1.5f, 7.5f, 2.32f, 11.99f, 2.32f)
                reflectiveCurveToRelative(8.73f, -0.82f, 11.99f, -2.32f)
                curveToRelative(1.33f, -0.6f, 2.8f, -1.48f, 4.01f, -2.66f)
                verticalLineToRelative(18.73f)
                curveToRelative(-0.15f, 2.53f, -2.38f, 4.44f, -5.05f, 5.66f)
                curveTo(32.08f, 43.22f, 28.21f, 44f, 24f, 44f)
                curveToRelative(-4.21f, 0f, -8.08f, -0.78f, -10.95f, -2.09f)
                curveToRelative(-2.67f, -1.22f, -4.9f, -3.13f, -5.04f, -5.66f)
                horizontalLineTo(8f)
                verticalLineTo(17.52f)
                close()
            }
        }.build()
        return _Database48!!
    }

@Suppress("ObjectPropertyName")
private var _Database48: ImageVector? = null

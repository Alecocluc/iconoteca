package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Database32: ImageVector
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
                moveTo(27f, 7f)
                curveToRelative(0f, -2.76f, -4.92f, -5f, -11f, -5f)
                reflectiveCurveTo(5f, 4.24f, 5f, 7f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 2.76f, 4.92f, 5f, 11f, 5f)
                reflectiveCurveToRelative(11f, -2.24f, 11f, -5f)
                verticalLineTo(7f)
                close()
                moveToRelative(-2f, 0f)
                curveToRelative(0f, 0.11f, -0.2f, 0.87f, -2.05f, 1.71f)
                arcTo(17.4f, 17.4f, 0f, false, true, 16f, 10f)
                arcToRelative(17.4f, 17.4f, 0f, false, true, -6.95f, -1.29f)
                curveTo(7.19f, 7.87f, 7f, 7.11f, 7f, 7f)
                curveToRelative(0f, -0.11f, 0.2f, -0.87f, 2.05f, -1.71f)
                arcTo(17.4f, 17.4f, 0f, false, true, 16f, 4f)
                curveToRelative(2.82f, 0f, 5.27f, 0.52f, 6.95f, 1.29f)
                curveTo(24.81f, 6.13f, 25f, 6.89f, 25f, 7f)
                close()
                moveToRelative(0f, 2.88f)
                verticalLineTo(25f)
                curveToRelative(0f, 0.11f, -0.2f, 0.87f, -2.05f, 1.71f)
                arcTo(17.4f, 17.4f, 0f, false, true, 16f, 28f)
                arcToRelative(17.4f, 17.4f, 0f, false, true, -6.95f, -1.29f)
                curveTo(7.19f, 25.87f, 7f, 25.11f, 7f, 25f)
                verticalLineTo(9.88f)
                curveTo(9f, 11.16f, 12.28f, 12f, 16f, 12f)
                curveToRelative(3.72f, 0f, 7f, -0.84f, 9f, -2.12f)
                close()
            }
        }.build()
        return _Database32!!
    }

@Suppress("ObjectPropertyName")
private var _Database32: ImageVector? = null

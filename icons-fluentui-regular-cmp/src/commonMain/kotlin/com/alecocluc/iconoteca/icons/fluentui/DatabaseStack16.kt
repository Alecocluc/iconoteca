package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DatabaseStack16: ImageVector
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
                verticalLineTo(9.54f)
                curveToRelative(0.9f, 0.59f, 2.33f, 0.96f, 4f, 0.96f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 4f, -0.96f)
                verticalLineToRelative(2.96f)
                curveToRelative(0f, 0.61f, -1.56f, 1.5f, -4f, 1.5f)
                close()
                moveToRelative(0f, -4.5f)
                curveToRelative(-2.44f, 0f, -4f, -0.89f, -4f, -1.5f)
                verticalLineTo(5.02f)
                arcTo(7.4f, 7.4f, 0f, false, false, 8f, 6f)
                arcToRelative(7.4f, 7.4f, 0f, false, false, 4f, -0.98f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.61f, -1.56f, 1.5f, -4f, 1.5f)
                close()
            }
        }.build()
        return _DatabaseStack16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseStack16: ImageVector? = null

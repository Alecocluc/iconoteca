package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DatabaseCheckmark16: ImageVector
    get() {
        if (_DatabaseCheckmark16 != null) {
            return _DatabaseCheckmark16!!
        }
        _DatabaseCheckmark16 = ImageVector.Builder(
            name = "DatabaseCheckmark16",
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
                curveToRelative(0f, 1.3f, 1.77f, 2.3f, 4.24f, 2.47f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.7f, -1.08f)
                curveTo(4.96f, 13.63f, 4f, 12.98f, 4f, 12.5f)
                verticalLineTo(5.02f)
                curveToRelative(1.21f, 0.7f, 2.6f, 1.04f, 4f, 0.98f)
                curveToRelative(1.4f, 0.06f, 2.79f, -0.28f, 4f, -0.98f)
                verticalLineToRelative(1f)
                curveToRelative(0.34f, 0.03f, 0.68f, 0.1f, 1f, 0.19f)
                verticalLineTo(3.5f)
                curveTo(13f, 2.08f, 10.85f, 1f, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(2.44f, 0f, 4f, 0.89f, 4f, 1.5f)
                reflectiveCurveTo(10.44f, 5f, 8f, 5f)
                reflectiveCurveToRelative(-4f, -0.89f, -4f, -1.5f)
                reflectiveCurveTo(5.56f, 2f, 8f, 2f)
                close()
                moveToRelative(8f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DatabaseCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseCheckmark16: ImageVector? = null

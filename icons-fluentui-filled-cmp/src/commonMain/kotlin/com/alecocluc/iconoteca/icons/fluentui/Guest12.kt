package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guest12: ImageVector
    get() {
        if (_Guest12 != null) {
            return _Guest12!!
        }
        _Guest12 = ImageVector.Builder(
            name = "Guest12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 1f)
                curveTo(2.67f, 1f, 2f, 1.67f, 2f, 2.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveTo(10f, 1.67f, 9.33f, 1f, 8.5f, 1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(2f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(7f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(4f, 7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                curveTo(8f, 8.5f, 7f, 9f, 6f, 9f)
                reflectiveCurveToRelative(-2f, -0.5f, -2f, -1.5f)
                close()
            }
        }.build()
        return _Guest12!!
    }

@Suppress("ObjectPropertyName")
private var _Guest12: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Grid28: ImageVector
    get() {
        if (_Grid28 != null) {
            return _Grid28!!
        }
        _Grid28 = ImageVector.Builder(
            name = "Grid28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 15f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5.5f)
                curveTo(4.01f, 25f, 3f, 24f, 3f, 22.75f)
                verticalLineToRelative(-5.5f)
                curveTo(3f, 16.01f, 4f, 15f, 5.25f, 15f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(12f, 0f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5.5f)
                curveTo(16.01f, 25f, 15f, 24f, 15f, 22.75f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(-12f, -12f)
                curveTo(11.99f, 3f, 13f, 4f, 13f, 5.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5.5f)
                curveTo(4.01f, 13f, 3f, 12f, 3f, 10.75f)
                verticalLineToRelative(-5.5f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(12f, 0f)
                curveTo(23.99f, 3f, 25f, 4f, 25f, 5.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5.5f)
                curveTo(16.01f, 13f, 15f, 12f, 15f, 10.75f)
                verticalLineToRelative(-5.5f)
                curveTo(15f, 4.01f, 16f, 3f, 17.25f, 3f)
                horizontalLineToRelative(5.5f)
                close()
            }
        }.build()
        return _Grid28!!
    }

@Suppress("ObjectPropertyName")
private var _Grid28: ImageVector? = null

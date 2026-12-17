package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Doctor48: ImageVector
    get() {
        if (_Doctor48 != null) {
            return _Doctor48!!
        }
        _Doctor48 = ImageVector.Builder(
            name = "Doctor48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 8.5f)
                verticalLineToRelative(8.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8.75f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-8.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(8.75f)
                verticalLineToRelative(-11f)
                horizontalLineToRelative(-8.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(16f, 8.25f)
                curveTo(16f, 7.01f, 17f, 6f, 18.25f, 6f)
                horizontalLineToRelative(11.5f)
                curveTo(30.99f, 6f, 32f, 7f, 32f, 8.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(7.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(32f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-11.5f)
                curveTo(17.01f, 42f, 16f, 41f, 16f, 39.75f)
                verticalLineTo(32f)
                horizontalLineTo(8.25f)
                curveTo(7.01f, 32f, 6f, 31f, 6f, 29.75f)
                verticalLineToRelative(-11.5f)
                curveTo(6f, 17.01f, 7f, 16f, 8.25f, 16f)
                horizontalLineTo(16f)
                verticalLineTo(8.25f)
                close()
            }
        }.build()
        return _Doctor48!!
    }

@Suppress("ObjectPropertyName")
private var _Doctor48: ImageVector? = null

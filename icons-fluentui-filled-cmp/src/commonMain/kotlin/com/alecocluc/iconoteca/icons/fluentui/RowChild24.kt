package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RowChild24: ImageVector
    get() {
        if (_RowChild24 != null) {
            return _RowChild24!!
        }
        _RowChild24 = ImageVector.Builder(
            name = "RowChild24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                curveTo(4.01f, 3f, 3f, 4f, 3f, 5.25f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(6f)
                verticalLineToRelative(4.25f)
                curveTo(6f, 16.55f, 7.46f, 18f, 9.25f, 18f)
                horizontalLineTo(12f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(9.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(11.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-3f)
                curveTo(21f, 4.01f, 20f, 3f, 18.75f, 3f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _RowChild24!!
    }

@Suppress("ObjectPropertyName")
private var _RowChild24: ImageVector? = null

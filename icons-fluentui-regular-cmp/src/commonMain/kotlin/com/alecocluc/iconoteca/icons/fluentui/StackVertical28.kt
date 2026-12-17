package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackVertical28: ImageVector
    get() {
        if (_StackVertical28 != null) {
            return _StackVertical28!!
        }
        _StackVertical28 = ImageVector.Builder(
            name = "StackVertical28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(17.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(-14.5f, 7.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(3f)
                curveToRelative(0.63f, -0.47f, 1.4f, -0.75f, 2.25f, -0.75f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.84f, 0f, 1.62f, 0.28f, 2.25f, 0.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(3f)
                curveTo(5.13f, 9.28f, 5.9f, 9f, 6.75f, 9f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.84f, 0f, 1.62f, 0.28f, 2.25f, 0.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _StackVertical28!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical28: ImageVector? = null

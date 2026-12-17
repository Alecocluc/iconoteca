package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackVertical28: ImageVector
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
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.75f)
                curveTo(5.78f, 17f, 5f, 17.78f, 5f, 18.75f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(-14.5f, 8f)
                curveTo(5.78f, 11f, 5f, 11.78f, 5f, 12.75f)
                verticalLineToRelative(2.68f)
                arcTo(3.73f, 3.73f, 0f, false, true, 6.75f, 15f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.63f, 0f, 1.23f, 0.16f, 1.75f, 0.43f)
                verticalLineToRelative(-2.68f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(0f, -6f)
                curveTo(5.78f, 5f, 5f, 5.78f, 5f, 6.75f)
                verticalLineToRelative(2.68f)
                arcTo(3.73f, 3.73f, 0f, false, true, 6.75f, 9f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.63f, 0f, 1.23f, 0.16f, 1.75f, 0.43f)
                verticalLineTo(6.75f)
                curveTo(23f, 5.78f, 22.22f, 5f, 21.25f, 5f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _StackVertical28!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical28: ImageVector? = null

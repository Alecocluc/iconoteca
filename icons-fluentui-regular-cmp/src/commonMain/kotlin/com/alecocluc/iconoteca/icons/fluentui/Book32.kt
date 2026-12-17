package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Book32: ImageVector
    get() {
        if (_Book32 != null) {
            return _Book32!!
        }
        _Book32 = ImageVector.Builder(
            name = "Book32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                close()
                moveToRelative(2f, 22f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(18.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(1.75f, -22f)
                curveTo(9.78f, 6f, 9f, 6.78f, 9f, 7.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-2.5f)
                curveTo(23f, 6.78f, 22.22f, 6f, 21.25f, 6f)
                horizontalLineToRelative(-10.5f)
                close()
                moveToRelative(0.25f, 4f)
                verticalLineTo(8f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _Book32!!
    }

@Suppress("ObjectPropertyName")
private var _Book32: ImageVector? = null

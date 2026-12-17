package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FormMultiple20: ImageVector
    get() {
        if (_FormMultiple20 != null) {
            return _FormMultiple20!!
        }
        _FormMultiple20 = ImageVector.Builder(
            name = "FormMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveToRelative(-0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(1f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.76f, 16f)
                arcTo(3f, 3f, 0f, false, false, 8f, 17f)
                horizontalLineToRelative(4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, -2.24f)
                verticalLineToRelative(6.74f)
                curveToRelative(0f, 0.12f, 0f, 0.24f, -0.02f, 0.36f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12.5f, 16f)
                horizontalLineTo(5.76f)
                close()
            }
        }.build()
        return _FormMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _FormMultiple20: ImageVector? = null

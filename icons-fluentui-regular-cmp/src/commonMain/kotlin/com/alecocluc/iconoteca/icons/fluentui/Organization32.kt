package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Organization32: ImageVector
    get() {
        if (_Organization32 != null) {
            return _Organization32!!
        }
        _Organization32 = ImageVector.Builder(
            name = "Organization32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(5f, 5f, 0f, false, false, -1f, 9.9f)
                verticalLineTo(15f)
                horizontalLineTo(9.73f)
                arcTo(2.73f, 2.73f, 0f, false, false, 7f, 17.73f)
                verticalLineToRelative(2.37f)
                arcToRelative(5f, 5f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2.37f)
                curveToRelative(0f, -0.4f, 0.33f, -0.73f, 0.73f, -0.73f)
                horizontalLineToRelative(12.54f)
                curveToRelative(0.4f, 0f, 0.73f, 0.33f, 0.73f, 0.73f)
                verticalLineToRelative(2.37f)
                arcToRelative(5f, 5f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2.37f)
                curveToRelative(0f, -1.5f, -1.22f, -2.73f, -2.73f, -2.73f)
                horizontalLineTo(17f)
                verticalLineToRelative(-3.1f)
                arcTo(5f, 5f, 0f, false, false, 16f, 2f)
                close()
                moveToRelative(-3f, 5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveTo(5f, 25f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(19f, -3f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
            }
        }.build()
        return _Organization32!!
    }

@Suppress("ObjectPropertyName")
private var _Organization32: ImageVector? = null

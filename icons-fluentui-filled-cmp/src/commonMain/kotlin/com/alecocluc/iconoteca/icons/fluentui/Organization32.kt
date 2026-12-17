package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Organization32: ImageVector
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
                moveTo(11f, 7f)
                arcToRelative(5f, 5f, 0f, true, true, 6f, 4.9f)
                verticalLineTo(15f)
                horizontalLineToRelative(5.27f)
                curveToRelative(1.5f, 0f, 2.73f, 1.22f, 2.73f, 2.73f)
                verticalLineToRelative(2.37f)
                arcToRelative(5f, 5f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2.37f)
                curveToRelative(0f, -0.4f, -0.33f, -0.73f, -0.73f, -0.73f)
                horizontalLineTo(9.73f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.73f)
                verticalLineToRelative(2.37f)
                arcToRelative(5f, 5f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2.37f)
                curveTo(7f, 16.23f, 8.22f, 15f, 9.73f, 15f)
                horizontalLineTo(15f)
                verticalLineToRelative(-3.1f)
                arcTo(5f, 5f, 0f, false, true, 11f, 7f)
                close()
            }
        }.build()
        return _Organization32!!
    }

@Suppress("ObjectPropertyName")
private var _Organization32: ImageVector? = null

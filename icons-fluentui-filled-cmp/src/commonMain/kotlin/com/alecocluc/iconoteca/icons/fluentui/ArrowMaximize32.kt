package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximize32: ImageVector
    get() {
        if (_ArrowMaximize32 != null) {
            return _ArrowMaximize32!!
        }
        _ArrowMaximize32 = ImageVector.Builder(
            name = "ArrowMaximize32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.25f, 3.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(10f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.77f)
                lineTo(7.77f, 26f)
                horizontalLineToRelative(6.98f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-10f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-10f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(6.98f)
                lineTo(24.23f, 6f)
                horizontalLineToRelative(-6.98f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _ArrowMaximize32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximize32: ImageVector? = null

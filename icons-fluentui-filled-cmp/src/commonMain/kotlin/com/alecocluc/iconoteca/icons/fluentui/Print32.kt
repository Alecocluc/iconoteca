package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Print32: ImageVector
    get() {
        if (_Print32 != null) {
            return _Print32!!
        }
        _Print32 = ImageVector.Builder(
            name = "Print32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6.5f)
                verticalLineTo(8f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 24f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(11f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(24f)
                horizontalLineToRelative(1.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(13f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 20.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8f, 6.5f)
                close()
                moveTo(11.5f, 5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                horizontalLineTo(10f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(9f, 19.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 25.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _Print32!!
    }

@Suppress("ObjectPropertyName")
private var _Print32: ImageVector? = null

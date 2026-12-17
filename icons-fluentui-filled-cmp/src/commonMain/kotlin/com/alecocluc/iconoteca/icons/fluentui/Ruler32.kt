package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ruler32: ImageVector
    get() {
        if (_Ruler32 != null) {
            return _Ruler32!!
        }
        _Ruler32 = ImageVector.Builder(
            name = "Ruler32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 23f, 5.5f)
                verticalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9f, 26.5f)
                verticalLineToRelative(-21f)
                close()
                moveToRelative(2f, 0.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Ruler32!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler32: ImageVector? = null

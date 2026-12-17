package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DarkTheme24: ImageVector
    get() {
        if (_DarkTheme24 != null) {
            return _DarkTheme24!!
        }
        _DarkTheme24 = ImageVector.Builder(
            name = "DarkTheme24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(0f, -1.5f)
                verticalLineToRelative(-17f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, 17f)
                close()
            }
        }.build()
        return _DarkTheme24!!
    }

@Suppress("ObjectPropertyName")
private var _DarkTheme24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DarkTheme20: ImageVector
    get() {
        if (_DarkTheme20 != null) {
            return _DarkTheme20!!
        }
        _DarkTheme20 = ImageVector.Builder(
            name = "DarkTheme20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                verticalLineToRelative(-13f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _DarkTheme20!!
    }

@Suppress("ObjectPropertyName")
private var _DarkTheme20: ImageVector? = null

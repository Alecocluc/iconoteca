package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Play32: ImageVector
    get() {
        if (_Play32 != null) {
            return _Play32!!
        }
        _Play32 = ImageVector.Builder(
            name = "Play32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.24f, 6.2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.24f, 1.3f)
                lineToRelative(15f, -8.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.6f)
                lineToRelative(-15f, -8.5f)
                close()
                moveTo(7f, 7.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.22f, -3.04f)
                lineToRelative(15f, 8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 6.09f)
                lineToRelative(-15f, 8.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
        }.build()
        return _Play32!!
    }

@Suppress("ObjectPropertyName")
private var _Play32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronLeft48: ImageVector
    get() {
        if (_ChevronLeft48 != null) {
            return _ChevronLeft48!!
        }
        _ChevronLeft48 = ImageVector.Builder(
            name = "ChevronLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.06f, 8.19f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineTo(18.62f, 23.75f)
                lineToRelative(13.44f, 13.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineToRelative(-14.5f, -14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(14.5f, -14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
            }
        }.build()
        return _ChevronLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLeft48: ImageVector? = null

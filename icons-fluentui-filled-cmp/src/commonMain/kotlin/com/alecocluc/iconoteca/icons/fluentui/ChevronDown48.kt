package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDown48: ImageVector
    get() {
        if (_ChevronDown48 != null) {
            return _ChevronDown48!!
        }
        _ChevronDown48 = ImageVector.Builder(
            name = "ChevronDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.44f, 15.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineTo(24f, 29.38f)
                lineToRelative(13.44f, -13.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 2.12f)
                lineToRelative(-14.5f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineToRelative(-14.5f, -14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                close()
            }
        }.build()
        return _ChevronDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown48: ImageVector? = null

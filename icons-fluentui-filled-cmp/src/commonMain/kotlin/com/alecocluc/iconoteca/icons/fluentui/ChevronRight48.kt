package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronRight48: ImageVector
    get() {
        if (_ChevronRight48 != null) {
            return _ChevronRight48!!
        }
        _ChevronRight48 = ImageVector.Builder(
            name = "ChevronRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.94f, 39.31f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(13.44f, -13.44f)
                lineToRelative(-13.44f, -13.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                lineToRelative(14.5f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-14.5f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                close()
            }
        }.build()
        return _ChevronRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight48: ImageVector? = null

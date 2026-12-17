package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDownUp24: ImageVector
    get() {
        if (_ChevronDownUp24 != null) {
            return _ChevronDownUp24!!
        }
        _ChevronDownUp24 = ImageVector.Builder(
            name = "ChevronDownUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.7f, 2.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(12f, 8.08f)
                lineToRelative(-5.3f, -5.3f)
                close()
                moveToRelative(0f, 18.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                lineTo(12f, 15.92f)
                lineToRelative(-5.3f, 5.3f)
                close()
            }
        }.build()
        return _ChevronDownUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDownUp24: ImageVector? = null

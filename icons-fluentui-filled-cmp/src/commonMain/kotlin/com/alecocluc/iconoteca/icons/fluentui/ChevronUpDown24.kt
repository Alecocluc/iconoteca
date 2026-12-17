package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronUpDown24: ImageVector
    get() {
        if (_ChevronUpDown24 != null) {
            return _ChevronUpDown24!!
        }
        _ChevronUpDown24 = ImageVector.Builder(
            name = "ChevronUpDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.79f, 8.39f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, 1.32f)
                lineTo(12f, 4.4f)
                lineToRelative(-5.3f, 5.3f)
                lineToRelative(-0.09f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, -1.5f)
                lineToRelative(6f, -6f)
                lineToRelative(0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, 0.08f)
                lineToRelative(6f, 6f)
                lineToRelative(0.08f, 0.1f)
                close()
                moveTo(5.21f, 15.6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, -1.32f)
                lineTo(12f, 19.6f)
                lineToRelative(5.3f, -5.3f)
                lineToRelative(0.09f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, 1.5f)
                lineToRelative(-6f, 6f)
                lineToRelative(-0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, -0.08f)
                lineToRelative(-6f, -6f)
                lineToRelative(-0.08f, -0.1f)
                close()
            }
        }.build()
        return _ChevronUpDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUpDown24: ImageVector? = null

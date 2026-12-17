package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronUpDown24: ImageVector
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
                moveTo(12.54f, 2.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 0f)
                lineTo(5.2f, 8.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.08f, 1.04f)
                lineTo(12f, 3.83f)
                lineToRelative(5.7f, 5.94f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, -1.04f)
                lineToRelative(-6.26f, -6.5f)
                close()
                moveToRelative(0f, 19.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, 0f)
                lineToRelative(-6.25f, -6.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.08f, -1.04f)
                lineTo(12f, 20.17f)
                lineToRelative(5.7f, -5.94f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.1f, 1.04f)
                lineToRelative(-6.26f, 6.5f)
                close()
            }
        }.build()
        return _ChevronUpDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUpDown24: ImageVector? = null

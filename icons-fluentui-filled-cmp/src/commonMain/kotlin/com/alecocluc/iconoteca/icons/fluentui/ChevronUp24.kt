package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronUp24: ImageVector
    get() {
        if (_ChevronUp24 != null) {
            return _ChevronUp24!!
        }
        _ChevronUp24 = ImageVector.Builder(
            name = "ChevronUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.3f, 15.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineTo(12f, 9.42f)
                lineToRelative(6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-7f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                close()
            }
        }.build()
        return _ChevronUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp24: ImageVector? = null

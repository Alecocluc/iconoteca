package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronUp28: ImageVector
    get() {
        if (_ChevronUp28 != null) {
            return _ChevronUp28!!
        }
        _ChevronUp28 = ImageVector.Builder(
            name = "ChevronUp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.7f, 18.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(14f, 10.42f)
                lineToRelative(-8.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(9f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(9f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                close()
            }
        }.build()
        return _ChevronUp28!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp28: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Search24: ImageVector
    get() {
        if (_Search24 != null) {
            return _Search24!!
        }
        _Search24 = ImageVector.Builder(
            name = "Search24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.1f, 17.16f)
                arcToRelative(8f, 8f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(4.62f, 4.62f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-4.62f, -4.62f)
                close()
                moveTo(17.5f, 11f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 13f, 0f)
                close()
            }
        }.build()
        return _Search24!!
    }

@Suppress("ObjectPropertyName")
private var _Search24: ImageVector? = null

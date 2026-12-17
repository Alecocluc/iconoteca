package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Search48: ImageVector
    get() {
        if (_Search48 != null) {
            return _Search48!!
        }
        _Search48 = ImageVector.Builder(
            name = "Search48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(31.4f, 33.16f)
                arcToRelative(16f, 16f, 0f, true, true, 1.77f, -1.77f)
                lineToRelative(9.47f, 9.48f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, 1.76f)
                lineToRelative(-9.47f, -9.47f)
                close()
                moveTo(34.5f, 21f)
                arcToRelative(13.5f, 13.5f, 0f, true, false, -27f, 0f)
                arcToRelative(13.5f, 13.5f, 0f, false, false, 27f, 0f)
                close()
            }
        }.build()
        return _Search48!!
    }

@Suppress("ObjectPropertyName")
private var _Search48: ImageVector? = null

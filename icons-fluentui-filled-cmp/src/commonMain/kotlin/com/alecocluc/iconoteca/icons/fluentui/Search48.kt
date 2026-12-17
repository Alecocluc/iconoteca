package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Search48: ImageVector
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
                moveTo(31.2f, 33.32f)
                arcToRelative(16f, 16f, 0f, true, true, 2.12f, -2.12f)
                lineToRelative(9.24f, 9.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineToRelative(-9.24f, -9.24f)
                close()
                moveTo(34f, 21f)
                arcToRelative(13f, 13f, 0f, true, false, -26f, 0f)
                arcToRelative(13f, 13f, 0f, false, false, 26f, 0f)
                close()
            }
        }.build()
        return _Search48!!
    }

@Suppress("ObjectPropertyName")
private var _Search48: ImageVector? = null

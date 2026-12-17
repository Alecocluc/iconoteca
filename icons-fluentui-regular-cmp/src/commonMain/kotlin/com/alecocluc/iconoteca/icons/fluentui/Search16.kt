package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Search16: ImageVector
    get() {
        if (_Search16 != null) {
            return _Search16!!
        }
        _Search16 = ImageVector.Builder(
            name = "Search16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.02f, 11.73f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(3.13f, 3.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.13f, -3.12f)
                close()
                moveTo(12f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
            }
        }.build()
        return _Search16!!
    }

@Suppress("ObjectPropertyName")
private var _Search16: ImageVector? = null

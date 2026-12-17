package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Circle16: ImageVector
    get() {
        if (_Circle16 != null) {
            return _Circle16!!
        }
        _Circle16 = ImageVector.Builder(
            name = "Circle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 14f)
                arcTo(6f, 6f, 0f, true, false, 8f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(0f, -1f)
                arcTo(5f, 5f, 0f, true, true, 8f, 3f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
            }
        }.build()
        return _Circle16!!
    }

@Suppress("ObjectPropertyName")
private var _Circle16: ImageVector? = null

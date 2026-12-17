package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Important16: ImageVector
    get() {
        if (_Important16 != null) {
            return _Important16!!
        }
        _Important16 = ImageVector.Builder(
            name = "Important16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.96f, 4.46f)
                arcToRelative(2.07f, 2.07f, 0f, true, true, 4.08f, 0f)
                lineToRelative(-0.86f, 4.56f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -2.36f, 0f)
                lineToRelative(-0.86f, -4.56f)
                close()
                moveTo(9.5f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _Important16!!
    }

@Suppress("ObjectPropertyName")
private var _Important16: ImageVector? = null

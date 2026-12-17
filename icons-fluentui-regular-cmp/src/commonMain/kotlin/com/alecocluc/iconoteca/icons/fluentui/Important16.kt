package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Important16: ImageVector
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
                moveTo(8.2f, 8.83f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, -0.4f, 0f)
                lineToRelative(-0.86f, -4.56f)
                arcToRelative(1.07f, 1.07f, 0f, true, true, 2.12f, 0f)
                lineTo(8.2f, 8.83f)
                close()
                moveTo(8f, 2f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, -2.04f, 2.46f)
                lineToRelative(0.86f, 4.56f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 2.36f, 0f)
                lineToRelative(0.86f, -4.56f)
                arcTo(2.07f, 2.07f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(0f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _Important16!!
    }

@Suppress("ObjectPropertyName")
private var _Important16: ImageVector? = null

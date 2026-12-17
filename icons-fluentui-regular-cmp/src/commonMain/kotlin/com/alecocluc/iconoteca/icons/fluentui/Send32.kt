package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Send32: ImageVector
    get() {
        if (_Send32 != null) {
            return _Send32!!
        }
        _Send32 = ImageVector.Builder(
            name = "Send32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.08f, 3.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, -1.8f)
                lineToRelative(25f, 12.49f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.68f)
                lineToRelative(-25f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, -1.8f)
                lineTo(5.95f, 16f)
                lineTo(2.08f, 3.97f)
                close()
                moveTo(7.73f, 17f)
                lineTo(4.35f, 27.52f)
                lineTo(27.38f, 16f)
                lineTo(4.35f, 4.48f)
                lineTo(7.73f, 15f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7.73f)
                close()
            }
        }.build()
        return _Send32!!
    }

@Suppress("ObjectPropertyName")
private var _Send32: ImageVector? = null

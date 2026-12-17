package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForward28: ImageVector
    get() {
        if (_ArrowForward28 != null) {
            return _ArrowForward28!!
        }
        _ArrowForward28 = ImageVector.Builder(
            name = "ArrowForward28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(4.29f, 4.3f)
                horizontalLineTo(13f)
                arcTo(10f, 10f, 0f, false, false, 3f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(8.59f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-6f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowForward28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward28: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReset24: ImageVector
    get() {
        if (_ArrowReset24 != null) {
            return _ArrowReset24!!
        }
        _ArrowReset24 = ImageVector.Builder(
            name = "ArrowReset24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.2f, 2.54f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineTo(5.42f, 5.75f)
                horizontalLineToRelative(7.84f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 6f, -6f)
                horizontalLineTo(5.41f)
                lineToRelative(1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowReset24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReset24: ImageVector? = null

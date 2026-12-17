package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDown24: ImageVector
    get() {
        if (_ArrowDown24 != null) {
            return _ArrowDown24!!
        }
        _ArrowDown24 = ImageVector.Builder(
            name = "ArrowDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.72f, 13.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.43f, -1.4f)
                lineTo(13f, 17.67f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(13.66f)
                lineTo(5.72f, 12.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.43f, 1.4f)
                lineToRelative(6.82f, 6.93f)
                curveToRelative(0.5f, 0.5f, 1.3f, 0.5f, 1.78f, 0f)
                lineToRelative(6.83f, -6.93f)
                close()
            }
        }.build()
        return _ArrowDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown24: ImageVector? = null

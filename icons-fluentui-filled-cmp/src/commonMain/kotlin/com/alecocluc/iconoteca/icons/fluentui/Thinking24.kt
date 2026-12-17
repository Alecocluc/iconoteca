package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Thinking24: ImageVector
    get() {
        if (_Thinking24 != null) {
            return _Thinking24!!
        }
        _Thinking24 = ImageVector.Builder(
            name = "Thinking24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(5.5f, -3f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5.41f, 5.41f, 0f, false, true, 5.33f, 4.47f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.76f, 3.76f, 0f, true, true, 0f, 7.53f)
                horizontalLineTo(6.6f)
                arcToRelative(3.76f, 3.76f, 0f, true, true, 0f, -7.53f)
                horizontalLineToRelative(0.08f)
                arcTo(5.41f, 5.41f, 0f, false, true, 12f, 2f)
                close()
            }
        }.build()
        return _Thinking24!!
    }

@Suppress("ObjectPropertyName")
private var _Thinking24: ImageVector? = null

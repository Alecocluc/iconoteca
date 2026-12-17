package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Oval20: ImageVector
    get() {
        if (_Oval20 != null) {
            return _Oval20!!
        }
        _Oval20 = ImageVector.Builder(
            name = "Oval20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(4f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                close()
                moveToRelative(6f, -5f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(4f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Oval20!!
    }

@Suppress("ObjectPropertyName")
private var _Oval20: ImageVector? = null

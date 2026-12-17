package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Oval16: ImageVector
    get() {
        if (_Oval16 != null) {
            return _Oval16!!
        }
        _Oval16 = ImageVector.Builder(
            name = "Oval16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(4f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                horizontalLineTo(6f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                close()
                moveToRelative(5f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                horizontalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Oval16!!
    }

@Suppress("ObjectPropertyName")
private var _Oval16: ImageVector? = null

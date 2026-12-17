package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Subtract24: ImageVector
    get() {
        if (_Subtract24 != null) {
            return _Subtract24!!
        }
        _Subtract24 = ImageVector.Builder(
            name = "Subtract24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 13f)
                horizontalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                close()
            }
        }.build()
        return _Subtract24!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract24: ImageVector? = null

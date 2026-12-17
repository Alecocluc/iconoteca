package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Oval24: ImageVector
    get() {
        if (_Oval24 != null) {
            return _Oval24!!
        }
        _Oval24 = ImageVector.Builder(
            name = "Oval24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(4f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                horizontalLineToRelative(-4f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                close()
                moveToRelative(8f, -6.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                horizontalLineToRelative(4f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Oval24!!
    }

@Suppress("ObjectPropertyName")
private var _Oval24: ImageVector? = null

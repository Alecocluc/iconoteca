package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronLeft32: ImageVector
    get() {
        if (_ChevronLeft32 != null) {
            return _ChevronLeft32!!
        }
        _ChevronLeft32 = ImageVector.Builder(
            name = "ChevronLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(11.42f, 16f)
                lineToRelative(9.3f, 9.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-10f, -10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(10f, -10f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ChevronLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLeft32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractCircle32: ImageVector
    get() {
        if (_SubtractCircle32 != null) {
            return _SubtractCircle32!!
        }
        _SubtractCircle32 = ImageVector.Builder(
            name = "SubtractCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 16f)
                arcToRelative(12f, 12f, 0f, true, false, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
                moveToRelative(-20f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _SubtractCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractCircle32: ImageVector? = null

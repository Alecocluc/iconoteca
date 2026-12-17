package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenGroup20: ImageVector
    get() {
        if (_DualScreenGroup20 != null) {
            return _DualScreenGroup20!!
        }
        _DualScreenGroup20 = ImageVector.Builder(
            name = "DualScreenGroup20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 16f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-1f, -12f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _DualScreenGroup20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenGroup20: ImageVector? = null

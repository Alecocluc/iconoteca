package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Mic32: ImageVector
    get() {
        if (_Mic32 != null) {
            return _Mic32!!
        }
        _Mic32 = ImageVector.Builder(
            name = "Mic32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
                moveToRelative(5f, 14f)
                verticalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, false, -10f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6.5f, 15f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(9f, 9f, 0f, true, false, 18f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(10f, 10f, 0f, false, true, -9.5f, 9.99f)
                verticalLineToRelative(3.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3.51f)
                arcTo(10f, 10f, 0f, false, true, 6f, 16f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Mic32!!
    }

@Suppress("ObjectPropertyName")
private var _Mic32: ImageVector? = null

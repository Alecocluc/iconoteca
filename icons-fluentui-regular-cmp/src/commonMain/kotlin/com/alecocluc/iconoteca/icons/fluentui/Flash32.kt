package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flash32: ImageVector
    get() {
        if (_Flash32 != null) {
            return _Flash32!!
        }
        _Flash32 = ImageVector.Builder(
            name = "Flash32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.1f, 3.37f)
                arcTo(2f, 2f, 0f, false, true, 12f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.87f, 2.7f)
                lineTo(20.9f, 10f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, 1.54f, 3.28f)
                lineTo(12.47f, 29.05f)
                curveToRelative(-1.7f, 2.06f, -5.01f, 0.36f, -4.34f, -2.23f)
                lineTo(10.42f, 18f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.9f, -2.63f)
                lineToRelative(4f, -12f)
                close()
                moveTo(12f, 4f)
                lineTo(8f, 16f)
                horizontalLineToRelative(3.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.98f, 1.25f)
                lineToRelative(-2.62f, 10.08f)
                curveToRelative(-0.13f, 0.51f, 0.53f, 0.85f, 0.87f, 0.44f)
                lineTo(24f, 12f)
                horizontalLineToRelative(-4.56f)
                arcToRelative(1f, 1f, 0f, false, true, -0.93f, -1.35f)
                lineTo(21f, 4f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Flash32!!
    }

@Suppress("ObjectPropertyName")
private var _Flash32: ImageVector? = null

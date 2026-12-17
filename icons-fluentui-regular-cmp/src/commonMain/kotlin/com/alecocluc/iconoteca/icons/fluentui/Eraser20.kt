package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eraser20: ImageVector
    get() {
        if (_Eraser20 != null) {
            return _Eraser20!!
        }
        _Eraser20 = ImageVector.Builder(
            name = "Eraser20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.2f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(4.24f, 4.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineTo(9.36f, 17f)
                horizontalLineToRelative(5.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(7.82f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.14f, -0.44f)
                lineToRelative(-4.24f, -4.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(8.76f, -8.76f)
                close()
                moveToRelative(1.41f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(5.53f, 9.52f)
                lineToRelative(4.95f, 4.95f)
                lineToRelative(6.36f, -6.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.71f)
                lineToRelative(-4.24f, -4.24f)
                close()
                moveTo(9.78f, 15.18f)
                lineToRelative(-4.95f, -4.95f)
                lineToRelative(-1.69f, 1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(4.25f, 4.25f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(1.7f, -1.7f)
                close()
            }
        }.build()
        return _Eraser20!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser20: ImageVector? = null

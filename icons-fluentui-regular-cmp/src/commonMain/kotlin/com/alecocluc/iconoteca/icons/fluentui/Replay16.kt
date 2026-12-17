package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Replay16: ImageVector
    get() {
        if (_Replay16 != null) {
            return _Replay16!!
        }
        _Replay16 = ImageVector.Builder(
            name = "Replay16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 3.67f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(2.8f)
                arcToRelative(6f, 6f, 0f, true, true, -0.78f, 3.5f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, -0.52f, -0.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.48f, 0.5f)
                arcTo(7f, 7f, 0f, true, false, 2.5f, 3.67f)
                close()
                moveTo(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, -0.87f)
                lineToRelative(3.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.74f)
                lineToRelative(-3.5f, 2f)
                arcTo(1f, 1f, 0f, false, true, 6f, 10f)
                verticalLineTo(6f)
                close()
                moveToRelative(4.5f, 2f)
                lineTo(7f, 6f)
                verticalLineToRelative(4f)
                lineToRelative(3.5f, -2f)
                close()
            }
        }.build()
        return _Replay16!!
    }

@Suppress("ObjectPropertyName")
private var _Replay16: ImageVector? = null

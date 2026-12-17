package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinRecycle24: ImageVector
    get() {
        if (_BinRecycle24 != null) {
            return _BinRecycle24!!
        }
        _BinRecycle24 = ImageVector.Builder(
            name = "BinRecycle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.8f, 5.6f)
                arcTo(3.25f, 3.25f, 0f, false, true, 7.03f, 2f)
                horizontalLineToRelative(9.93f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3.6f)
                lineTo(18.64f, 20f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.24f, 2f)
                horizontalLineTo(7.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.24f, -2f)
                lineTo(3.8f, 5.6f)
                close()
                moveTo(5.3f, 5f)
                horizontalLineToRelative(13.4f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.74f, -1.5f)
                horizontalLineTo(7.03f)
                curveToRelative(-0.89f, 0f, -1.6f, 0.66f, -1.73f, 1.5f)
                close()
                moveToRelative(6.5f, 5.4f)
                curveToRelative(0.1f, -0.14f, 0.3f, -0.14f, 0.4f, 0f)
                lineToRelative(0.68f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.24f, -0.82f)
                lineToRelative(-0.66f, -1f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.91f, 0f)
                lineToRelative(-0.67f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.24f, 0.83f)
                lineToRelative(0.67f, -1f)
                close()
                moveToRelative(-1.9f, 3.23f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.3f, -0.77f)
                lineToRelative(-0.36f, 0.6f)
                arcToRelative(2f, 2f, 0f, false, false, 1.72f, 3.03f)
                horizontalLineToRelative(0.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, -0.76f)
                lineToRelative(0.36f, -0.6f)
                close()
                moveToRelative(4.47f, -1.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.26f, 1.03f)
                lineToRelative(0.36f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.76f)
                horizontalLineToRelative(-0.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.71f, -3.03f)
                lineToRelative(-0.36f, -0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, -0.26f)
                close()
            }
        }.build()
        return _BinRecycle24!!
    }

@Suppress("ObjectPropertyName")
private var _BinRecycle24: ImageVector? = null

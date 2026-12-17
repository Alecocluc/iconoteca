package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Replay20: ImageVector
    get() {
        if (_Replay20 != null) {
            return _Replay20!!
        }
        _Replay20 = ImageVector.Builder(
            name = "Replay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 6f)
                arcToRelative(7f, 7f, 0f, true, true, -1.24f, 3.57f)
                arcTo(0.53f, 0.53f, 0f, false, false, 2.5f, 9f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, -0.48f, 0.44f)
                lineTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, 1.5f, -4.66f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.25f)
                close()
                moveToRelative(5.24f, 0.88f)
                arcTo(1f, 1f, 0f, false, false, 8f, 7.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.5f, 0.87f)
                lineToRelative(3.99f, -2.25f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.74f)
                lineToRelative(-4f, -2.25f)
                close()
            }
        }.build()
        return _Replay20!!
    }

@Suppress("ObjectPropertyName")
private var _Replay20: ImageVector? = null

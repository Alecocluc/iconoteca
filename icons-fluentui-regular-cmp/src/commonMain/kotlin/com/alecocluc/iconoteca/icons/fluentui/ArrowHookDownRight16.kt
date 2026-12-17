package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownRight16: ImageVector
    get() {
        if (_ArrowHookDownRight16 != null) {
            return _ArrowHookDownRight16!!
        }
        _ArrowHookDownRight16 = ImageVector.Builder(
            name = "ArrowHookDownRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.88f, 5.1f)
                arcTo(3.4f, 3.4f, 0f, false, true, 7.5f, 4f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -1.88f, 0.77f)
                arcTo(2.6f, 2.6f, 0f, false, false, 5f, 7.5f)
                curveToRelative(0f, 0.64f, 0.22f, 1.27f, 0.62f, 1.73f)
                curveToRelative(0.4f, 0.45f, 1.02f, 0.77f, 1.88f, 0.77f)
                horizontalLineToRelative(3.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.29f, 11f)
                horizontalLineTo(7.5f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, -2.62f, -1.1f)
                arcTo(3.6f, 3.6f, 0f, false, true, 4f, 7.5f)
                curveToRelative(0f, -0.86f, 0.28f, -1.73f, 0.88f, -2.4f)
                close()
            }
        }.build()
        return _ArrowHookDownRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownRight16: ImageVector? = null

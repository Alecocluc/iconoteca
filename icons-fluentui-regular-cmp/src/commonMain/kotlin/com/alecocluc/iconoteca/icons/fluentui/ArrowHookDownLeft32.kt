package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownLeft32: ImageVector
    get() {
        if (_ArrowHookDownLeft32 != null) {
            return _ArrowHookDownLeft32!!
        }
        _ArrowHookDownLeft32 = ImageVector.Builder(
            name = "ArrowHookDownLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.36f, 7f)
                arcTo(7f, 7f, 0f, false, true, 19f, 21f)
                horizontalLineTo(9.41f)
                lineToRelative(3.3f, 3.3f)
                lineToRelative(0.07f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.4f)
                lineToRelative(-0.08f, -0.06f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineTo(9.4f, 19f)
                horizontalLineTo(19f)
                arcToRelative(5f, 5f, 0f, false, false, 0.26f, -10f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(9.36f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft32: ImageVector? = null

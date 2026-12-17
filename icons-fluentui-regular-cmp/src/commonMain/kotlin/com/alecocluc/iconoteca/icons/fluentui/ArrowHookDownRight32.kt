package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownRight32: ImageVector
    get() {
        if (_ArrowHookDownRight32 != null) {
            return _ArrowHookDownRight32!!
        }
        _ArrowHookDownRight32 = ImageVector.Builder(
            name = "ArrowHookDownRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-9.26f)
                arcTo(5f, 5f, 0f, false, false, 13f, 19f)
                horizontalLineToRelative(9.59f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5f, 5f)
                lineToRelative(-0.08f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.41f)
                lineToRelative(0.06f, -0.08f)
                lineTo(22.6f, 21f)
                horizontalLineTo(13f)
                arcToRelative(7f, 7f, 0f, false, true, -0.36f, -14f)
                horizontalLineTo(22f)
                close()
            }
        }.build()
        return _ArrowHookDownRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownRight32: ImageVector? = null

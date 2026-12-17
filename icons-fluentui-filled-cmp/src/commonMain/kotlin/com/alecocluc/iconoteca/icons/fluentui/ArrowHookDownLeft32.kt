package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookDownLeft32: ImageVector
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
                moveTo(18.75f, 7f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 0f, 14.5f)
                horizontalLineToRelative(-8.48f)
                lineToRelative(2.86f, 2.87f)
                lineToRelative(0.09f, 0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.75f)
                lineToRelative(-0.1f, -0.09f)
                lineToRelative(-5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 1.76f)
                lineTo(10.27f, 19f)
                horizontalLineToRelative(8.48f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 0f, -9.5f)
                horizontalLineTo(10f)
                arcTo(1.25f, 1.25f, 0f, false, true, 10f, 7f)
                horizontalLineToRelative(8.75f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft32: ImageVector? = null

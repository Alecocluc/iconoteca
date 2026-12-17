package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookUpLeft32: ImageVector
    get() {
        if (_ArrowHookUpLeft32 != null) {
            return _ArrowHookUpLeft32!!
        }
        _ArrowHookUpLeft32 = ImageVector.Builder(
            name = "ArrowHookUpLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.46f, 5.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-0.09f, 0.1f)
                lineToRelative(-2.86f, 2.86f)
                horizontalLineToRelative(8.48f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 0f, 14.5f)
                horizontalLineTo(10f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(8.75f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 0f, -9.5f)
                horizontalLineToRelative(-8.48f)
                lineToRelative(2.86f, 2.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(5f, -5f)
                lineToRelative(0.1f, -0.09f)
                close()
            }
        }.build()
        return _ArrowHookUpLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpLeft32: ImageVector? = null

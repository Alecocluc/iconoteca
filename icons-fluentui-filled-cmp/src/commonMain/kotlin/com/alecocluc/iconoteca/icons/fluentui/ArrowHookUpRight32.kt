package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookUpRight32: ImageVector
    get() {
        if (_ArrowHookUpRight32 != null) {
            return _ArrowHookUpRight32!!
        }
        _ArrowHookUpRight32 = ImageVector.Builder(
            name = "ArrowHookUpRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.87f, 5.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.67f, -0.09f)
                lineToRelative(0.1f, 0.09f)
                lineToRelative(5f, 5f)
                curveToRelative(0.48f, 0.48f, 0.48f, 1.28f, 0f, 1.76f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, -1.76f)
                lineTo(21.73f, 13f)
                horizontalLineToRelative(-8.48f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, 0f, 9.5f)
                horizontalLineTo(22f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-8.75f)
                arcToRelative(7.25f, 7.25f, 0f, true, true, 0f, -14.5f)
                horizontalLineToRelative(8.48f)
                lineToRelative(-2.86f, -2.87f)
                lineToRelative(-0.09f, -0.1f)
                curveToRelative(-0.4f, -0.48f, -0.37f, -1.2f, 0.09f, -1.66f)
                close()
            }
        }.build()
        return _ArrowHookUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpRight32: ImageVector? = null

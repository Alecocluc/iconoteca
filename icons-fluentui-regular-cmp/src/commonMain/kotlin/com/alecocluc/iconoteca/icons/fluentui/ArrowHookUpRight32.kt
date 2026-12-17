package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookUpRight32: ImageVector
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
                moveTo(19.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.33f, -0.08f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineTo(22.6f, 13f)
                horizontalLineTo(13f)
                arcToRelative(5f, 5f, 0f, false, false, -0.26f, 10f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-9.36f)
                arcTo(7f, 7f, 0f, false, true, 13f, 11f)
                horizontalLineToRelative(9.59f)
                lineToRelative(-3.3f, -3.3f)
                lineToRelative(-0.07f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, true, 0.07f, -1.34f)
                close()
            }
        }.build()
        return _ArrowHookUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpRight32: ImageVector? = null

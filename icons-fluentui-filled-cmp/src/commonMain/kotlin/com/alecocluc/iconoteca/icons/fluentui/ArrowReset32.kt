package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReset32: ImageVector
    get() {
        if (_ArrowReset32 != null) {
            return _ArrowReset32!!
        }
        _ArrowReset32 = ImageVector.Builder(
            name = "ArrowReset32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.88f, 3.12f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineTo(6.02f, 7.75f)
                horizontalLineTo(17.5f)
                arcTo(10.75f, 10.75f, 0f, true, true, 6.75f, 18.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(8.25f, 8.25f, 0f, true, false, 8.25f, -8.25f)
                horizontalLineTo(6.02f)
                lineToRelative(2.86f, 2.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _ArrowReset32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReset32: ImageVector? = null

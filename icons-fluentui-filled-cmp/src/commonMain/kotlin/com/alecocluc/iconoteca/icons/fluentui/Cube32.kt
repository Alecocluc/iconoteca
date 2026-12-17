package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cube32: ImageVector
    get() {
        if (_Cube32 != null) {
            return _Cube32!!
        }
        _Cube32 = ImageVector.Builder(
            name = "Cube32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 2.76f)
                arcToRelative(6f, 6f, 0f, false, true, 4.3f, 0f)
                lineToRelative(9.93f, 3.81f)
                arcTo(3f, 3f, 0f, false, true, 30f, 9.37f)
                verticalLineToRelative(13.26f)
                arcToRelative(3f, 3f, 0f, false, true, -1.92f, 2.8f)
                lineToRelative(-9.93f, 3.81f)
                arcToRelative(6f, 6f, 0f, false, true, -4.3f, 0f)
                lineToRelative(-9.93f, -3.81f)
                arcTo(3f, 3f, 0f, false, true, 2f, 22.63f)
                verticalLineTo(9.37f)
                arcToRelative(3f, 3f, 0f, false, true, 1.92f, -2.8f)
                lineToRelative(9.93f, -3.81f)
                close()
                moveToRelative(-4.46f, 7.32f)
                arcToRelative(1f, 1f, 0f, false, false, -0.78f, 1.84f)
                lineTo(15f, 14.66f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-6.34f)
                lineToRelative(6.4f, -2.74f)
                arcToRelative(1f, 1f, 0f, true, false, -0.8f, -1.84f)
                lineTo(16f, 12.91f)
                lineToRelative(-6.6f, -2.83f)
                close()
            }
        }.build()
        return _Cube32!!
    }

@Suppress("ObjectPropertyName")
private var _Cube32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cube32: ImageVector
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
                moveTo(9.4f, 10.08f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 1.84f)
                lineToRelative(6.4f, 2.74f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-6.34f)
                lineToRelative(6.4f, -2.74f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, -1.84f)
                lineTo(16f, 12.91f)
                lineToRelative(-6.6f, -2.83f)
                close()
                moveToRelative(8.75f, -7.32f)
                arcToRelative(6f, 6f, 0f, false, false, -4.3f, 0f)
                lineTo(3.92f, 6.57f)
                arcTo(3f, 3f, 0f, false, false, 2f, 9.37f)
                verticalLineToRelative(13.26f)
                arcToRelative(3f, 3f, 0f, false, false, 1.92f, 2.8f)
                lineToRelative(9.93f, 3.81f)
                arcToRelative(6f, 6f, 0f, false, false, 4.3f, 0f)
                lineToRelative(9.93f, -3.81f)
                arcToRelative(3f, 3f, 0f, false, false, 1.92f, -2.8f)
                verticalLineTo(9.37f)
                arcToRelative(3f, 3f, 0f, false, false, -1.92f, -2.8f)
                lineToRelative(-9.93f, -3.81f)
                close()
                moveToRelative(-3.59f, 1.86f)
                arcToRelative(4f, 4f, 0f, false, true, 2.88f, 0f)
                lineToRelative(9.92f, 3.82f)
                arcToRelative(1f, 1f, 0f, false, true, 0.64f, 0.93f)
                verticalLineToRelative(13.26f)
                arcToRelative(1f, 1f, 0f, false, true, -0.64f, 0.93f)
                lineToRelative(-9.92f, 3.82f)
                arcToRelative(4f, 4f, 0f, false, true, -2.88f, 0f)
                lineToRelative(-9.92f, -3.82f)
                arcToRelative(1f, 1f, 0f, false, true, -0.64f, -0.93f)
                verticalLineTo(9.37f)
                arcToRelative(1f, 1f, 0f, false, true, 0.64f, -0.93f)
                lineToRelative(9.92f, -3.82f)
                close()
            }
        }.build()
        return _Cube32!!
    }

@Suppress("ObjectPropertyName")
private var _Cube32: ImageVector? = null

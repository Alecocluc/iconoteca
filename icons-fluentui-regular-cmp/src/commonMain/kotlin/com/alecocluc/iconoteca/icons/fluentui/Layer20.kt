package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Layer20: ImageVector
    get() {
        if (_Layer20 != null) {
            return _Layer20!!
        }
        _Layer20 = ImageVector.Builder(
            name = "Layer20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 3.12f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0f)
                lineTo(3.47f, 6.64f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.72f)
                lineToRelative(6.02f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0f)
                lineToRelative(6.01f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.72f)
                lineToRelative(-6f, -3.52f)
                close()
                moveToRelative(-1f, 1.16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0f)
                lineTo(16f, 7.5f)
                lineToRelative(-5.5f, 3.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0f)
                lineTo(3.99f, 7.5f)
                lineToRelative(5.5f, -3.22f)
                close()
                moveTo(3.06f, 9.65f)
                lineToRelative(6.44f, 3.62f)
                arcToRelative(1f, 1f, 0f, false, false, 0.98f, 0f)
                lineToRelative(6.44f, -3.62f)
                arcToRelative(1f, 1f, 0f, false, true, -0.42f, 1.26f)
                lineToRelative(-6f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.01f, 0f)
                lineToRelative(-6.01f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.42f, -1.26f)
                close()
                moveToRelative(0f, 2.45f)
                lineToRelative(6.44f, 3.63f)
                arcToRelative(1f, 1f, 0f, false, false, 0.98f, 0f)
                lineToRelative(6.44f, -3.63f)
                arcToRelative(1f, 1f, 0f, false, true, -0.42f, 1.26f)
                lineToRelative(-6f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.01f, 0f)
                lineToRelative(-6.01f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.42f, -1.26f)
                close()
            }
        }.build()
        return _Layer20!!
    }

@Suppress("ObjectPropertyName")
private var _Layer20: ImageVector? = null

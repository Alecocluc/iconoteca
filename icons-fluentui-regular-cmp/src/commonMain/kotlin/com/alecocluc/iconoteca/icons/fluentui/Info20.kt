package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Info20: ImageVector
    get() {
        if (_Info20 != null) {
            return _Info20!!
        }
        _Info20 = ImageVector.Builder(
            name = "Info20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.09f)
                verticalLineToRelative(4.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.1f)
                verticalLineTo(8.91f)
                close()
                moveToRelative(0.3f, -2.16f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _Info20!!
    }

@Suppress("ObjectPropertyName")
private var _Info20: ImageVector? = null

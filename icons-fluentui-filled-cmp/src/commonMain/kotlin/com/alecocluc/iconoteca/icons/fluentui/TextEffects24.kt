package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextEffects24: ImageVector
    get() {
        if (_TextEffects24 != null) {
            return _TextEffects24!!
        }
        _TextEffects24 = ImageVector.Builder(
            name = "TextEffects24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.76f, 3.82f)
                arcToRelative(3f, 3f, 0f, false, false, -5.52f, 0f)
                lineToRelative(-4.26f, 9.94f)
                lineToRelative(-0.05f, 0.12f)
                lineToRelative(-1.69f, 3.94f)
                arcToRelative(3f, 3f, 0f, false, false, 5.52f, 2.36f)
                lineTo(9.69f, 18f)
                horizontalLineToRelative(4.62f)
                lineToRelative(0.93f, 2.18f)
                arcToRelative(3f, 3f, 0f, true, false, 5.52f, -2.36f)
                lineToRelative(-1.69f, -3.94f)
                arcToRelative(2.9f, 2.9f, 0f, false, false, -0.05f, -0.12f)
                lineToRelative(-4.26f, -9.94f)
                close()
                moveToRelative(-1.84f, 0.79f)
                lineToRelative(4.28f, 9.98f)
                lineToRelative(0.01f, 0.04f)
                lineToRelative(1.71f, 3.98f)
                arcToRelative(1f, 1f, 0f, true, true, -1.84f, 0.78f)
                lineTo(15.63f, 16f)
                horizontalLineTo(8.37f)
                lineToRelative(-1.45f, 3.4f)
                arcToRelative(1f, 1f, 0f, true, true, -1.84f, -0.8f)
                lineToRelative(1.7f, -3.97f)
                lineToRelative(0.02f, -0.04f)
                lineToRelative(4.28f, -9.98f)
                arcToRelative(1f, 1f, 0f, false, true, 1.84f, 0f)
                close()
                moveTo(14.77f, 14f)
                horizontalLineTo(9.23f)
                lineTo(12f, 7.54f)
                lineTo(14.77f, 14f)
                close()
            }
        }.build()
        return _TextEffects24!!
    }

@Suppress("ObjectPropertyName")
private var _TextEffects24: ImageVector? = null

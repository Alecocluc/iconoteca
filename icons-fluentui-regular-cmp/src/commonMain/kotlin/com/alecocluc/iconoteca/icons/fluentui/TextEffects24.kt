package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextEffects24: ImageVector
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
                moveTo(14.3f, 4.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.6f, 0f)
                lineToRelative(-4.26f, 9.94f)
                lineToRelative(-0.05f, 0.1f)
                lineToRelative(-1.69f, 3.96f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 4.6f, 1.96f)
                lineToRelative(1.06f, -2.48f)
                horizontalLineToRelative(5.28f)
                lineToRelative(1.06f, 2.48f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.6f, -1.96f)
                lineToRelative(-1.7f, -3.95f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.04f, -0.1f)
                lineTo(14.3f, 4.01f)
                close()
                moveToRelative(-1.8f, 8.48f)
                lineToRelative(-0.5f, -1.15f)
                lineToRelative(-0.5f, 1.15f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(0.42f, -7.9f)
                lineToRelative(4.28f, 9.99f)
                lineToRelative(0.01f, 0.04f)
                lineToRelative(1.71f, 3.98f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, 0.78f)
                lineTo(15.63f, 16f)
                horizontalLineTo(8.37f)
                lineToRelative(-1.45f, 3.4f)
                arcToRelative(1f, 1f, 0f, true, true, -1.84f, -0.8f)
                lineToRelative(1.7f, -3.97f)
                lineToRelative(0.02f, -0.04f)
                lineToRelative(4.28f, -9.98f)
                arcToRelative(1f, 1f, 0f, false, true, 1.84f, 0f)
                close()
                moveToRelative(1.85f, 9.4f)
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

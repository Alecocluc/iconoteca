package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextEffects20: ImageVector
    get() {
        if (_TextEffects20 != null) {
            return _TextEffects20!!
        }
        _TextEffects20 = ImageVector.Builder(
            name = "TextEffects20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.09f, 3.9f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.18f, 0f)
                lineTo(4.9f, 11.37f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.04f, 0.1f)
                lineToRelative(-1.2f, 2.95f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.18f, 1.68f)
                lineToRelative(0.64f, -1.59f)
                horizontalLineToRelative(3.04f)
                lineToRelative(0.64f, 1.6f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.18f, -1.7f)
                lineToRelative(-1.2f, -2.95f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -0.04f, -0.1f)
                lineTo(12.1f, 3.92f)
                close()
                moveToRelative(-1.4f, 0.57f)
                lineToRelative(3.04f, 7.48f)
                verticalLineToRelative(0.03f)
                lineToRelative(1.22f, 2.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineTo(12.54f, 13f)
                horizontalLineTo(7.47f)
                lineToRelative(-1.02f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.56f)
                lineToRelative(1.21f, -2.99f)
                lineToRelative(0.02f, -0.03f)
                lineTo(9.3f, 4.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.39f, 0f)
                close()
                moveToRelative(1.23f, 7.03f)
                horizontalLineTo(8.08f)
                lineTo(10f, 6.75f)
                lineToRelative(1.92f, 4.75f)
                close()
            }
        }.build()
        return _TextEffects20!!
    }

@Suppress("ObjectPropertyName")
private var _TextEffects20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNote124: ImageVector
    get() {
        if (_MusicNote124 != null) {
            return _MusicNote124!!
        }
        _MusicNote124 = ImageVector.Builder(
            name = "MusicNote124",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.51f, 2.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.01f, 0.7f)
                verticalLineToRelative(12.13f)
                arcToRelative(4f, 4f, 0f, true, false, 1.5f, 3.37f)
                verticalLineTo(8.83f)
                lineToRelative(6.99f, 2.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.01f, -0.7f)
                verticalLineTo(7.48f)
                curveToRelative(0f, -1.35f, -0.84f, -2.56f, -2.1f, -3.04f)
                lineToRelative(-6.39f, -2.4f)
                close()
                moveTo(10.5f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(8f, -8.33f)
                lineTo(12f, 7.23f)
                verticalLineToRelative(-3.4f)
                lineToRelative(5.36f, 2.01f)
                curveToRelative(0.69f, 0.26f, 1.14f, 0.91f, 1.14f, 1.64f)
                verticalLineToRelative(2.19f)
                close()
            }
        }.build()
        return _MusicNote124!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote124: ImageVector? = null

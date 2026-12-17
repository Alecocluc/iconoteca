package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNote120: ImageVector
    get() {
        if (_MusicNote120 != null) {
            return _MusicNote120!!
        }
        _MusicNote120 = ImageVector.Builder(
            name = "MusicNote120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.15f, 2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.65f, 0.48f)
                verticalLineToRelative(9.9f)
                arcTo(3.24f, 3.24f, 0f, false, false, 4f, 14.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 6.5f, -0.25f)
                verticalLineTo(7.18f)
                lineToRelative(5.85f, 1.8f)
                arcTo(0.5f, 0.5f, 0f, false, false, 17f, 8.5f)
                verticalLineTo(5.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.76f, -2.4f)
                lineToRelative(-5.1f, -1.56f)
                close()
                moveTo(16f, 7.82f)
                lineToRelative(-5.5f, -1.69f)
                verticalLineTo(3.18f)
                lineToRelative(4.44f, 1.36f)
                curveToRelative(0.63f, 0.2f, 1.06f, 0.78f, 1.06f, 1.44f)
                verticalLineToRelative(1.84f)
                close()
                moveTo(5f, 14.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
            }
        }.build()
        return _MusicNote120!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote120: ImageVector? = null

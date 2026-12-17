package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNote2Play20: ImageVector
    get() {
        if (_MusicNote2Play20 != null) {
            return _MusicNote2Play20!!
        }
        _MusicNote2Play20 = ImageVector.Builder(
            name = "MusicNote2Play20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.7f, 2.23f)
                arcToRelative(1f, 1f, 0f, false, true, 1.3f, 0.95f)
                verticalLineToRelative(6.03f)
                curveToRelative(-0.32f, -0.1f, -0.66f, -0.16f, -1f, -0.19f)
                verticalLineTo(6.18f)
                lineTo(8f, 8.37f)
                verticalLineToRelative(7.13f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, -2f)
                verticalLineTo(5.37f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, -0.96f)
                lineToRelative(7f, -2.18f)
                close()
                moveTo(8f, 7.32f)
                lineToRelative(7f, -2.19f)
                verticalLineTo(3.18f)
                lineTo(8f, 5.37f)
                verticalLineToRelative(1.95f)
                close()
                moveTo(5.5f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(13.5f, 0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.26f, -0.44f)
                lineToRelative(-3f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, 0.44f)
                verticalLineToRelative(3.3f)
                curveToRelative(0f, 0.38f, 0.4f, 0.62f, 0.74f, 0.44f)
                lineToRelative(3f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.88f)
                close()
            }
        }.build()
        return _MusicNote2Play20!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote2Play20: ImageVector? = null

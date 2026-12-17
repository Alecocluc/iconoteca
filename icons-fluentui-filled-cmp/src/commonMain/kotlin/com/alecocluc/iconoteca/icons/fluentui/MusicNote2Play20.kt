package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MusicNote2Play20: ImageVector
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
                moveTo(15.99f, 3.02f)
                arcToRelative(1f, 1f, 0f, false, false, -1.29f, -0.8f)
                lineToRelative(-7f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.7f, 0.95f)
                verticalLineToRelative(8.13f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 2f)
                verticalLineTo(8.37f)
                lineToRelative(7f, -2.19f)
                verticalLineToRelative(2.84f)
                curveToRelative(0.34f, 0.03f, 0.68f, 0.1f, 1f, 0.19f)
                verticalLineTo(3.18f)
                lineToRelative(-0.01f, -0.16f)
                close()
                moveTo(19f, 14.5f)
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

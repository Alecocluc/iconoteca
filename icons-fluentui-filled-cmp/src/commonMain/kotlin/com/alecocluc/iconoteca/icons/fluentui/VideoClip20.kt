package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClip20: ImageVector
    get() {
        if (_VideoClip20 != null) {
            return _VideoClip20!!
        }
        _VideoClip20 = ImageVector.Builder(
            name = "VideoClip20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 3f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(4.27f, 4.08f)
                lineToRelative(4f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.84f)
                lineToRelative(-4f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.77f, -0.42f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.77f, -0.42f)
                close()
            }
        }.build()
        return _VideoClip20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip20: ImageVector? = null

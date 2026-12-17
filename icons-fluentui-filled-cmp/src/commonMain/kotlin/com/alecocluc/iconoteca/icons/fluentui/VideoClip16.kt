package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClip16: ImageVector
    get() {
        if (_VideoClip16 != null) {
            return _VideoClip16!!
        }
        _VideoClip16 = ImageVector.Builder(
            name = "VideoClip16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(4.5f, 0.32f)
                verticalLineToRelative(4.36f)
                curveToRelative(0f, 0.25f, 0.27f, 0.4f, 0.49f, 0.27f)
                lineToRelative(3.26f, -1.99f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, 0f, -0.92f)
                lineToRelative(-3.26f, -2f)
                arcToRelative(0.32f, 0.32f, 0f, false, false, -0.49f, 0.28f)
                close()
            }
        }.build()
        return _VideoClip16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip16: ImageVector? = null

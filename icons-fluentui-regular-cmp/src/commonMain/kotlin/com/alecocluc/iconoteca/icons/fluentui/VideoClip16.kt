package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClip16: ImageVector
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
                moveTo(6.5f, 5.82f)
                verticalLineToRelative(4.36f)
                curveToRelative(0f, 0.25f, 0.27f, 0.4f, 0.49f, 0.27f)
                lineToRelative(3.26f, -1.99f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, 0f, -0.92f)
                lineToRelative(-3.26f, -2f)
                arcToRelative(0.32f, 0.32f, 0f, false, false, -0.49f, 0.28f)
                close()
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(3f, 5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _VideoClip16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip16: ImageVector? = null

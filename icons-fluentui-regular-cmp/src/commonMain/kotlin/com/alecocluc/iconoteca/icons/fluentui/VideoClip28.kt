package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClip28: ImageVector
    get() {
        if (_VideoClip28 != null) {
            return _VideoClip28!!
        }
        _VideoClip28 = ImageVector.Builder(
            name = "VideoClip28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 20.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 4f)
                horizontalLineTo(5.75f)
                close()
                moveTo(3.5f, 7.75f)
                curveToRelative(0f, -1.24f, 1.01f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(6.5f, 2.5f)
                verticalLineToRelative(7.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.47f, 0.88f)
                lineToRelative(7f, -3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.76f)
                lineToRelative(-7f, -3.75f)
                arcToRelative(1f, 1f, 0f, false, false, -1.47f, 0.88f)
                close()
            }
        }.build()
        return _VideoClip28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip28: ImageVector? = null

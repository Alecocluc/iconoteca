package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClip24: ImageVector
    get() {
        if (_VideoClip24 != null) {
            return _VideoClip24!!
        }
        _VideoClip24 = ImageVector.Builder(
            name = "VideoClip24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveTo(9f, 9.25f)
                arcToRelative(1f, 1f, 0f, false, true, 1.48f, -0.88f)
                lineToRelative(5f, 2.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.76f)
                lineToRelative(-5f, 2.75f)
                arcTo(1f, 1f, 0f, false, true, 9f, 14.75f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _VideoClip24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip24: ImageVector? = null

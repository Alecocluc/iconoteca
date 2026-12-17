package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClipMultiple16: ImageVector
    get() {
        if (_VideoClipMultiple16 != null) {
            return _VideoClipMultiple16!!
        }
        _VideoClipMultiple16 = ImageVector.Builder(
            name = "VideoClipMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 2f)
                curveTo(3.01f, 2f, 2f, 3f, 2f, 4.25f)
                verticalLineToRelative(5.5f)
                curveTo(2f, 10.99f, 3f, 12f, 4.25f, 12f)
                horizontalLineToRelative(6.5f)
                curveTo(11.99f, 12f, 13f, 11f, 13f, 9.75f)
                verticalLineToRelative(-5.5f)
                curveTo(13f, 3.01f, 12f, 2f, 10.75f, 2f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(6f, 9f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.4f, 0.45f, -0.63f, 0.78f, -0.41f)
                lineToRelative(3f, 2f)
                curveToRelative(0.3f, 0.2f, 0.3f, 0.63f, 0f, 0.83f)
                lineToRelative(-3f, 2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 9f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(7.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14f, 10.25f)
                verticalLineTo(4f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(4.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 11.25f, 14f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _VideoClipMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipMultiple16: ImageVector? = null

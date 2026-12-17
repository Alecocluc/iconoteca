package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClipMultiple20: ImageVector
    get() {
        if (_VideoClipMultiple20 != null) {
            return _VideoClipMultiple20!!
        }
        _VideoClipMultiple20 = ImageVector.Builder(
            name = "VideoClipMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 11.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.6f, 0.67f, -0.95f, 1.17f, -0.61f)
                lineToRelative(3.61f, 2.45f)
                curveToRelative(0.3f, 0.2f, 0.3f, 0.63f, 0f, 0.82f)
                lineToRelative(-3.6f, 2.46f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 11.25f)
                close()
                moveTo(2f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 5.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 12.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(4.5f, 4f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, 12f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(4.5f)
                close()
            }
        }.build()
        return _VideoClipMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipMultiple20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClipMultiple20: ImageVector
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
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(7f, 6.76f)
                curveToRelative(0f, -0.6f, 0.67f, -0.96f, 1.17f, -0.62f)
                lineToRelative(3.61f, 2.45f)
                curveToRelative(0.3f, 0.2f, 0.3f, 0.63f, 0f, 0.82f)
                lineToRelative(-3.6f, 2.46f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 11.25f)
                verticalLineToRelative(-4.5f)
                close()
                moveTo(6.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineTo(13f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _VideoClipMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipMultiple20: ImageVector? = null

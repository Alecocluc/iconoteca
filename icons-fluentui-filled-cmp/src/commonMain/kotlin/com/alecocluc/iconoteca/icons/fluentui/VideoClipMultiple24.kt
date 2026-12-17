package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClipMultiple24: ImageVector
    get() {
        if (_VideoClipMultiple24 != null) {
            return _VideoClipMultiple24!!
        }
        _VideoClipMultiple24 = ImageVector.Builder(
            name = "VideoClipMultiple24",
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
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9f)
                curveTo(19f, 4.45f, 17.54f, 3f, 15.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveTo(8f, 13.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.6f, 0.66f, -0.95f, 1.15f, -0.63f)
                lineToRelative(4.62f, 2.96f)
                curveToRelative(0.31f, 0.2f, 0.31f, 0.64f, 0f, 0.84f)
                lineToRelative(-4.62f, 2.96f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 13.25f)
                close()
                moveTo(7.75f, 21f)
                curveToRelative(-1.15f, 0f, -2.16f, -0.6f, -2.74f, -1.5f)
                horizontalLineToRelative(11.24f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20f, 15.75f)
                verticalLineTo(6.01f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.59f, 1.5f, 2.74f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _VideoClipMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipMultiple24: ImageVector? = null

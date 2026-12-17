package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClipMultiple24: ImageVector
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
                moveTo(8f, 7.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.6f, 0.66f, 0.95f, 1.15f, 0.63f)
                lineToRelative(4.62f, -2.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.84f)
                lineTo(9.15f, 7.12f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 7.75f)
                close()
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
                moveTo(3.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9f)
                close()
                moveTo(5.01f, 19.5f)
                curveToRelative(0.58f, 0.9f, 1.59f, 1.5f, 2.74f, 1.5f)
                horizontalLineToRelative(8.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineToRelative(9.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineTo(5.01f)
                close()
            }
        }.build()
        return _VideoClipMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipMultiple24: ImageVector? = null

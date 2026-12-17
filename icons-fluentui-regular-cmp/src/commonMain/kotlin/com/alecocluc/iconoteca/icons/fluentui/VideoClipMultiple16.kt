package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClipMultiple16: ImageVector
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
                moveTo(6f, 5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.4f, 0.44f, 0.63f, 0.78f, 0.41f)
                lineToRelative(3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.83f)
                lineToRelative(-3f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 5f)
                close()
                moveToRelative(-4f, -0.75f)
                curveTo(2f, 3.01f, 3f, 2f, 4.25f, 2f)
                horizontalLineToRelative(6.5f)
                curveTo(11.99f, 2f, 13f, 3f, 13f, 4.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-6.5f)
                curveTo(3.01f, 12f, 2f, 11f, 2f, 9.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(4.25f, 3f)
                curveTo(3.56f, 3f, 3f, 3.56f, 3f, 4.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                curveTo(12f, 3.56f, 11.44f, 3f, 10.75f, 3f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(4f, 13f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineToRelative(5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15f, 10.25f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineToRelative(6.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 11.25f, 13f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _VideoClipMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipMultiple16: ImageVector? = null

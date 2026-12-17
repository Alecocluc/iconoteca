package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClipOptimize16: ImageVector
    get() {
        if (_VideoClipOptimize16 != null) {
            return _VideoClipOptimize16!!
        }
        _VideoClipOptimize16 = ImageVector.Builder(
            name = "VideoClipOptimize16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 1f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(4.5f, 5.68f)
                verticalLineTo(5.82f)
                curveToRelative(0f, -0.25f, 0.27f, -0.4f, 0.49f, -0.27f)
                lineToRelative(3.26f, 1.99f)
                curveToRelative(0.34f, 0.21f, 0.34f, 0.71f, 0f, 0.92f)
                lineToRelative(-3.26f, 2f)
                arcToRelative(0.32f, 0.32f, 0f, false, true, -0.49f, -0.28f)
                close()
                moveTo(4.5f, 14f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4.5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcTo(3.5f, 3.5f, 0f, false, true, 15f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(11.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(-6f, -11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 13f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 3f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(4f, 5.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _VideoClipOptimize16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipOptimize16: ImageVector? = null

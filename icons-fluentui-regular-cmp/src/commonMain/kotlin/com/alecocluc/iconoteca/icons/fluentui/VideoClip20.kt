package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClip20: ImageVector
    get() {
        if (_VideoClip20 != null) {
            return _VideoClip20!!
        }
        _VideoClip20 = ImageVector.Builder(
            name = "VideoClip20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.77f, 7.08f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 7.5f)
                verticalLineToRelative(5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0.42f)
                lineToRelative(4f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.01f, -0.84f)
                lineToRelative(-4f, -2.5f)
                close()
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 3f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(3f, 5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
            }
        }.build()
        return _VideoClip20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip20: ImageVector? = null

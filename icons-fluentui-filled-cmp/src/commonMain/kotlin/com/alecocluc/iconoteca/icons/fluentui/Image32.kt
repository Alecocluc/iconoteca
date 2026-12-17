package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Image32: ImageVector
    get() {
        if (_Image32 != null) {
            return _Image32!!
        }
        _Image32 = ImageVector.Builder(
            name = "Image32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                curveToRelative(0f, 0.85f, 0.24f, 1.64f, 0.64f, 2.32f)
                lineToRelative(10.6f, -10.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.53f, 0f)
                lineToRelative(10.59f, 10.6f)
                curveToRelative(0.4f, -0.69f, 0.64f, -1.48f, 0.64f, -2.33f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(17f, 8f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(2.47f, 17.26f)
                lineTo(16.35f, 17.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(5.03f, 28.26f)
                curveToRelative(0.7f, 0.47f, 1.56f, 0.74f, 2.47f, 0.74f)
                horizontalLineToRelative(17f)
                curveToRelative(0.91f, 0f, 1.76f, -0.27f, 2.47f, -0.74f)
                close()
            }
        }.build()
        return _Image32!!
    }

@Suppress("ObjectPropertyName")
private var _Image32: ImageVector? = null

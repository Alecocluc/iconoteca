package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Image16: ImageVector
    get() {
        if (_Image16 != null) {
            return _Image16!!
        }
        _Image16 = ImageVector.Builder(
            name = "Image16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.51f, 0.15f, 0.98f, 0.41f, 1.38f)
                lineTo(6.8f, 8.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(4.39f, 4.39f)
                curveToRelative(0.26f, -0.4f, 0.41f, -0.87f, 0.41f, -1.38f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(7f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(1.38f, 8.09f)
                lineTo(8.5f, 9.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -1f, 0f)
                lineTo(3.13f, 13.6f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(7f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                close()
            }
        }.build()
        return _Image16!!
    }

@Suppress("ObjectPropertyName")
private var _Image16: ImageVector? = null

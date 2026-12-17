package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Image16: ImageVector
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
                moveTo(11.5f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.65f)
                lineTo(6.8f, 8.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(3.65f, 3.66f)
                curveToRelative(0.1f, -0.2f, 0.15f, -0.42f, 0.15f, -0.65f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(7.65f, 9.85f)
                lineTo(8.5f, 9.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -1f, 0f)
                lineToRelative(-3.65f, 3.65f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                horizontalLineToRelative(7f)
                curveToRelative(0.23f, 0f, 0.45f, -0.05f, 0.65f, -0.15f)
                close()
            }
        }.build()
        return _Image16!!
    }

@Suppress("ObjectPropertyName")
private var _Image16: ImageVector? = null

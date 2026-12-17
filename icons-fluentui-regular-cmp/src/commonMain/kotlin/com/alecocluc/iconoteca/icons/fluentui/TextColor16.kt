package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextColor16: ImageVector
    get() {
        if (_TextColor16 != null) {
            return _TextColor16!!
        }
        _TextColor16 = ImageVector.Builder(
            name = "TextColor16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.46f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-3f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineTo(6.19f, 7f)
                horizontalLineTo(9.8f)
                lineToRelative(0.73f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.4f)
                lineToRelative(-3f, -7f)
                close()
                moveTo(9.38f, 6f)
                horizontalLineTo(6.62f)
                lineTo(8f, 2.77f)
                lineTo(9.38f, 6f)
                close()
                moveTo(3.5f, 10f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(3f, 11.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _TextColor16!!
    }

@Suppress("ObjectPropertyName")
private var _TextColor16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowDevEdit16: ImageVector
    get() {
        if (_WindowDevEdit16 != null) {
            return _WindowDevEdit16!!
        }
        _WindowDevEdit16 = ImageVector.Builder(
            name = "WindowDevEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 1f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 3.5f)
                verticalLineToRelative(2.73f)
                curveToRelative(-0.33f, 0.14f, -0.63f, 0.34f, -0.9f, 0.61f)
                lineToRelative(-0.1f, 0.1f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.49f)
                curveToRelative(-0.23f, 0.3f, -0.4f, 0.64f, -0.51f, 1f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(9.35f, 4.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.3f)
                lineTo(7.95f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.3f, -0.85f)
                lineTo(9.29f, 8.5f)
                lineTo(7.65f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                close()
                moveToRelative(-4f, -2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(4.71f, 8.5f)
                lineToRelative(1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(1.63f, 6.23f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _WindowDevEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowDevEdit16: ImageVector? = null

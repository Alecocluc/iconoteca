package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowDevEdit16: ImageVector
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
                moveTo(3.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 3.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(2.98f)
                curveToRelative(0.1f, -0.36f, 0.28f, -0.7f, 0.5f, -1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.94f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(0.27f, -0.27f, 0.57f, -0.47f, 0.9f, -0.6f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(4.45f, 10f)
                lineToRelative(2.55f, -2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.3f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(9.29f, 8.5f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.3f, 0.85f)
                close()
                moveTo(12f, 4f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(4f)
                close()
                moveTo(6.35f, 6.15f)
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

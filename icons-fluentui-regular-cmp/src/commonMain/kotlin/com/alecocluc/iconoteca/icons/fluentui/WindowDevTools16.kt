package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowDevTools16: ImageVector
    get() {
        if (_WindowDevTools16 != null) {
            return _WindowDevTools16!!
        }
        _WindowDevTools16 = ImageVector.Builder(
            name = "WindowDevTools16",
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
                verticalLineToRelative(1.53f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.95f)
                lineToRelative(-0.72f, 0.72f)
                curveToRelative(-0.08f, 0.09f, -0.17f, 0.18f, -0.24f, 0.28f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(7.93f, 3.22f)
                lineToRelative(-0.58f, -0.57f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.74f, 0.75f)
                curveToRelative(0.14f, -0.3f, 0.32f, -0.6f, 0.54f, -0.88f)
                close()
                moveTo(2f, 4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineTo(4f)
                close()
                moveToRelative(4.35f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.71f, 8.5f)
                lineToRelative(1.64f, -1.65f)
                close()
                moveToRelative(6.54f, -0.83f)
                curveToRelative(0.37f, 0.05f, 0.47f, 0.48f, 0.21f, 0.75f)
                lineToRelative(-0.97f, 0.97f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.13f, 2.13f)
                lineToRelative(0.97f, -0.97f)
                curveToRelative(0.27f, -0.26f, 0.7f, -0.16f, 0.75f, 0.2f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, -4.68f, 3.73f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.13f, -2.13f)
                lineToRelative(2.73f, -2.73f)
                arcToRelative(3.52f, 3.52f, 0f, false, true, 3.72f, -4.68f)
                close()
            }
        }.build()
        return _WindowDevTools16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowDevTools16: ImageVector? = null

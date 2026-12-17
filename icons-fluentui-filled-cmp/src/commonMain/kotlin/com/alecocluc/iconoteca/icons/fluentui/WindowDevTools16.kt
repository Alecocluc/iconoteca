package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowDevTools16: ImageVector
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
                moveTo(3.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 3.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(2f)
                curveToRelative(0.06f, -0.1f, 0.15f, -0.2f, 0.23f, -0.28f)
                lineToRelative(0.72f, -0.72f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(0.03f)
                curveToRelative(0.33f, -0.04f, 0.67f, -0.04f, 1f, 0f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(5.43f, 5.72f)
                lineToRelative(-0.58f, -0.57f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.74f, 0.75f)
                curveToRelative(0.14f, -0.3f, 0.32f, -0.6f, 0.54f, -0.88f)
                close()
                moveToRelative(-2.58f, 0.13f)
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

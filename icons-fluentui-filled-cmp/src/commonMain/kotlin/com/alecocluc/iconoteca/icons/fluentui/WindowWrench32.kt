package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowWrench32: ImageVector
    get() {
        if (_WindowWrench32 != null) {
            return _WindowWrench32!!
        }
        _WindowWrench32 = ImageVector.Builder(
            name = "WindowWrench32",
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
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(7.16f)
                curveToRelative(-0.08f, -0.67f, 0f, -1.36f, 0.26f, -2f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(3.69f)
                lineToRelative(0.07f, 0.02f)
                curveToRelative(0.68f, 0.13f, 1.93f, 0.74f, 1.93f, 2.29f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(12.9f, 27.27f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, -3.54f)
                lineToRelative(3.44f, -3.43f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 6.1f, -7.23f)
                curveToRelative(0.37f, 0.07f, 0.48f, 0.51f, 0.22f, 0.77f)
                lineToRelative(-1.89f, 1.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 3.53f)
                lineToRelative(1.89f, -1.89f)
                curveToRelative(0.26f, -0.26f, 0.7f, -0.15f, 0.77f, 0.22f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -7.02f, 6.17f)
                lineToRelative(-3.5f, 3.5f)
                close()
            }
        }.build()
        return _WindowWrench32!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench32: ImageVector? = null

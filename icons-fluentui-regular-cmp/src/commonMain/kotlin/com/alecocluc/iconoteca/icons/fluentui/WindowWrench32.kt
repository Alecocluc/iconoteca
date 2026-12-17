package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowWrench32: ImageVector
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
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(17f)
                curveToRelative(0f, -1.55f, -1.25f, -2.16f, -1.93f, -2.29f)
                lineToRelative(-0.07f, -0.02f)
                verticalLineTo(11f)
                horizontalLineTo(5f)
                verticalLineToRelative(13.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(7.42f)
                arcToRelative(4.01f, 4.01f, 0f, false, false, -0.26f, 2f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(7.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(22f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(8.68f, 24f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.68f, -2.27f)
                lineToRelative(3.44f, -3.43f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 6.1f, -7.23f)
                curveToRelative(0.37f, 0.07f, 0.48f, 0.51f, 0.22f, 0.77f)
                lineToRelative(-1.89f, 1.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 3.53f)
                lineToRelative(1.89f, -1.89f)
                curveToRelative(0.26f, -0.26f, 0.7f, -0.15f, 0.77f, 0.22f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -7.02f, 6.17f)
                lineToRelative(-3.5f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16.17f, 29f)
                close()
            }
        }.build()
        return _WindowWrench32!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench32: ImageVector? = null

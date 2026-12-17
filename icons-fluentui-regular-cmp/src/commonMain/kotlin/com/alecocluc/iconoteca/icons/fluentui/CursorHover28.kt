package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHover28: ImageVector
    get() {
        if (_CursorHover28 != null) {
            return _CursorHover28!!
        }
        _CursorHover28 = ImageVector.Builder(
            name = "CursorHover28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 5f)
                horizontalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(11.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23.25f, 22f)
                horizontalLineToRelative(-0.07f)
                curveToRelative(0.15f, -0.51f, 0.06f, -1.06f, -0.24f, -1.5f)
                horizontalLineToRelative(0.31f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6f)
                verticalLineTo(22f)
                horizontalLineToRelative(-6f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 19.25f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(11.03f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, 0.53f)
                verticalLineToRelative(12.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.33f, 0.48f)
                lineToRelative(3.39f, -4.07f)
                curveToRelative(0.05f, -0.07f, 0.14f, -0.1f, 0.23f, -0.09f)
                lineToRelative(4.7f, 0.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.63f, -1.27f)
                lineToRelative(-9f, -9f)
                close()
                moveToRelative(0.22f, 11.2f)
                verticalLineToRelative(-8.86f)
                lineToRelative(6.13f, 6.13f)
                lineToRelative(-2.47f, -0.35f)
                curveToRelative(-0.6f, -0.09f, -1.2f, 0.14f, -1.6f, 0.6f)
                lineToRelative(-2.06f, 2.49f)
                close()
            }
        }.build()
        return _CursorHover28!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover28: ImageVector? = null

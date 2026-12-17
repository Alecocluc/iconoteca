package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHover48: ImageVector
    get() {
        if (_CursorHover48 != null) {
            return _CursorHover48!!
        }
        _CursorHover48 = ImageVector.Builder(
            name = "CursorHover48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 8.75f, 8f)
                horizontalLineToRelative(30.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 44f, 12.75f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 2.4f, -1.78f, 4.39f, -4.1f, 4.7f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -0.85f, -1.5f)
                lineToRelative(-0.95f, -0.95f)
                horizontalLineToRelative(1.15f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-18.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(18f)
                verticalLineTo(36f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 31.25f)
                verticalLineToRelative(-18.5f)
                close()
                moveToRelative(18.13f, 7.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.13f, 0.88f)
                verticalLineToRelative(21.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.29f, 0.7f)
                lineToRelative(4.96f, -7.33f)
                curveToRelative(0.17f, -0.27f, 0.5f, -0.39f, 0.8f, -0.3f)
                lineToRelative(8.39f, 2.14f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.2f, -2.1f)
                lineToRelative(-15.5f, -15.5f)
                close()
                moveToRelative(0.37f, 18.3f)
                verticalLineToRelative(-14.4f)
                lineTo(32.64f, 34.4f)
                lineToRelative(-3.97f, -1.02f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.5f, 1.33f)
                lineToRelative(-2.67f, 3.95f)
                close()
            }
        }.build()
        return _CursorHover48!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover48: ImageVector? = null

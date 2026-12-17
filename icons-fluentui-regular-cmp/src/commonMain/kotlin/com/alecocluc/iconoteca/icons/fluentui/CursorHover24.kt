package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHover24: ImageVector
    get() {
        if (_CursorHover24 != null) {
            return _CursorHover24!!
        }
        _CursorHover24 = ImageVector.Builder(
            name = "CursorHover24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 5.5f)
                horizontalLineToRelative(-15f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineTo(9f)
                verticalLineTo(18f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 15.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 22f, 6.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.02f, 2.45f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.7f, -1.11f)
                lineToRelative(-0.33f, -0.34f)
                horizontalLineToRelative(0.55f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-8.22f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, 0.53f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.42f)
                lineToRelative(2.46f, -3.58f)
                lineToRelative(4.27f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.68f, -1.27f)
                lineToRelative(-7.5f, -7.5f)
                close()
                moveToRelative(0.22f, 8.62f)
                verticalLineToRelative(-6.28f)
                lineTo(15.94f, 17f)
                lineToRelative(-2.29f, -0.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.77f, 0.3f)
                lineToRelative(-1.38f, 2.02f)
                close()
            }
        }.build()
        return _CursorHover24!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorHover24: ImageVector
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
                moveTo(4.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineTo(9f)
                verticalLineToRelative(-7.25f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.78f, -1.41f)
                lineToRelative(7.5f, 7.5f)
                curveToRelative(0.38f, 0.27f, 0.62f, 0.68f, 0.7f, 1.11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 22f, 15.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 19.5f, 4f)
                horizontalLineToRelative(-15f)
                close()
                moveToRelative(6.78f, 6.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, 0.53f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.42f)
                lineToRelative(2.46f, -3.58f)
                lineToRelative(4.27f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.68f, -1.27f)
                lineToRelative(-7.5f, -7.5f)
                close()
            }
        }.build()
        return _CursorHover24!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Poll32: ImageVector
    get() {
        if (_Poll32 != null) {
            return _Poll32!!
        }
        _Poll32 = ImageVector.Builder(
            name = "Poll32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 19f, 6.5f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 15.5f, 3f)
                close()
                moveToRelative(0f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13f, 6.5f)
                verticalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                close()
                moveTo(29f, 12.5f)
                verticalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-13f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                close()
                moveTo(25.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                close()
                moveTo(9f, 25.5f)
                verticalLineToRelative(-7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                close()
                moveToRelative(-6f, -7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Poll32!!
    }

@Suppress("ObjectPropertyName")
private var _Poll32: ImageVector? = null

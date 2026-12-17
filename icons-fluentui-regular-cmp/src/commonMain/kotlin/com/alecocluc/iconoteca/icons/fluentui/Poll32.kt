package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Poll32: ImageVector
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
                moveTo(12f, 6.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-19f)
                close()
                moveTo(15.5f, 5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(19f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-19f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(6.5f, 7.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(3.5f, -1.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(-20f, 4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 18.5f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 15f)
                close()
                moveTo(4f, 18.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Poll32!!
    }

@Suppress("ObjectPropertyName")
private var _Poll32: ImageVector? = null

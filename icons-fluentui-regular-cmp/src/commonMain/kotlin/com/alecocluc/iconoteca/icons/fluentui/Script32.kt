package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Script32: ImageVector
    get() {
        if (_Script32 != null) {
            return _Script32!!
        }
        _Script32 = ImageVector.Builder(
            name = "Script32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(16.13f)
                arcToRelative(4f, 4f, 0f, false, true, -4.22f, 3.86f)
                verticalLineTo(30f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(15f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-8f, 18f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.73f, 0.2f, -1.41f, 0.54f, -2f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                close()
                moveToRelative(2f, -20f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveTo(4f, 24f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10.54f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -0.54f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Script32!!
    }

@Suppress("ObjectPropertyName")
private var _Script32: ImageVector? = null

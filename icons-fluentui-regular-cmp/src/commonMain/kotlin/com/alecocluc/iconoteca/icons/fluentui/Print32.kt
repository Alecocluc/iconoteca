package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Print32: ImageVector
    get() {
        if (_Print32 != null) {
            return _Print32!!
        }
        _Print32 = ImageVector.Builder(
            name = "Print32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(7.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(1.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-11f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7f, 25.5f)
                verticalLineTo(24f)
                horizontalLineTo(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 2f, 20.5f)
                verticalLineTo(13f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(1f)
                verticalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 11.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(3.5f, 3.5f, 0f, false, true, 24f, 6.5f)
                close()
                moveToRelative(-14f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(12f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                close()
                moveToRelative(-1f, 19f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(6f)
                close()
                moveTo(25f, 22f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineToRelative(11f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineTo(22f)
                close()
            }
        }.build()
        return _Print32!!
    }

@Suppress("ObjectPropertyName")
private var _Print32: ImageVector? = null

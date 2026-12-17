package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpen32: ImageVector
    get() {
        if (_BookOpen32 != null) {
            return _BookOpen32!!
        }
        _BookOpen32 = ImageVector.Builder(
            name = "BookOpen32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 26.33f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 28f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 16f, 5.67f)
                arcTo(4.5f, 4.5f, 0f, false, true, 19.5f, 4f)
                horizontalLineTo(28f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.5f, -1.67f)
                close()
                moveTo(17f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineTo(28f)
                verticalLineTo(6f)
                horizontalLineToRelative(-8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17f, 8.5f)
                close()
                moveToRelative(-2f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 6f)
                horizontalLineTo(4f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-15f)
                close()
            }
        }.build()
        return _BookOpen32!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen32: ImageVector? = null

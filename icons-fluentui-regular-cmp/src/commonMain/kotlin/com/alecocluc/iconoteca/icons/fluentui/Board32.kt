package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Board32: ImageVector
    get() {
        if (_Board32 != null) {
            return _Board32!!
        }
        _Board32 = ImageVector.Builder(
            name = "Board32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveTo(5f, 24.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(15f)
                verticalLineTo(12f)
                horizontalLineTo(5f)
                verticalLineToRelative(12.5f)
                close()
                moveTo(17f, 22f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(22f)
                horizontalLineTo(17f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(10f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineTo(17f)
                verticalLineToRelative(15f)
                close()
                moveTo(7.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _Board32!!
    }

@Suppress("ObjectPropertyName")
private var _Board32: ImageVector? = null

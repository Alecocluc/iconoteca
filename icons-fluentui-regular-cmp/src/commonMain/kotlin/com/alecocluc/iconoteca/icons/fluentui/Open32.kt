package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Open32: ImageVector
    get() {
        if (_Open32 != null) {
            return _Open32!!
        }
        _Open32 = ImageVector.Builder(
            name = "Open32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 27f)
                horizontalLineToRelative(15f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(4.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineToRelative(-15f)
                arcTo(5.5f, 5.5f, 0f, false, true, 3f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(5.5f, 5.5f, 0f, false, true, 8.5f, 3f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8.5f)
                close()
                moveTo(18f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-7.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(25.58f, 5f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _Open32!!
    }

@Suppress("ObjectPropertyName")
private var _Open32: ImageVector? = null

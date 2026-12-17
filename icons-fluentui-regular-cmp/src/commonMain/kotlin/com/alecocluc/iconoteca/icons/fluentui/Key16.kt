package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Key16: ImageVector
    get() {
        if (_Key16 != null) {
            return _Key16!!
        }
        _Key16 = ImageVector.Builder(
            name = "Key16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 12f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 11f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(4f, 4f, 0f, true, false, -3.84f, -2.87f)
                lineTo(2.3f, 11f)
                arcToRelative(1f, 1f, 0f, false, false, -0.29f, 0.7f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
                moveTo(7f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 3f, 3f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.3f)
                lineToRelative(4.09f, -4.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.11f, -0.54f)
                arcTo(3f, 3f, 0f, false, true, 7f, 6f)
                close()
            }
        }.build()
        return _Key16!!
    }

@Suppress("ObjectPropertyName")
private var _Key16: ImageVector? = null

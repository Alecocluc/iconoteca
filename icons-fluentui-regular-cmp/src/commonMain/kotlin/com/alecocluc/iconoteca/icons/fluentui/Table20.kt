package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Table20: ImageVector
    get() {
        if (_Table20 != null) {
            return _Table20!!
        }
        _Table20 = ImageVector.Builder(
            name = "Table20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(-13f, 9f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                close()
                moveToRelative(8f, -1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(2.5f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineTo(14.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14.5f, 16f)
                close()
                moveTo(12f, 8f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                close()
                moveToRelative(-1f, -4f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineTo(14.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                close()
                moveTo(7f, 4f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                verticalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.5f, 4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _Table20!!
    }

@Suppress("ObjectPropertyName")
private var _Table20: ImageVector? = null

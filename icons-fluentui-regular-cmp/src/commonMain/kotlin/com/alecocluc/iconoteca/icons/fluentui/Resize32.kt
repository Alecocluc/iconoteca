package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Resize32: ImageVector
    get() {
        if (_Resize32 != null) {
            return _Resize32!!
        }
        _Resize32 = ImageVector.Builder(
            name = "Resize32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
                moveTo(5f, 24.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 14f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                close()
                moveTo(15.5f, 29f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 16.5f)
                verticalLineToRelative(8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(6.5f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(23f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(7f, -15f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                close()
            }
        }.build()
        return _Resize32!!
    }

@Suppress("ObjectPropertyName")
private var _Resize32: ImageVector? = null

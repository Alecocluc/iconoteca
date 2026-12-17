package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareHint32: ImageVector
    get() {
        if (_SquareHint32 != null) {
            return _SquareHint32!!
        }
        _SquareHint32 = ImageVector.Builder(
            name = "SquareHint32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(4f, 19f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(23f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4f)
                close()
                moveTo(9f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.25f)
                arcTo(4.75f, 4.75f, 0f, false, false, 3f, 7.75f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 5f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveTo(8f, 29f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 24.25f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.25f)
                arcTo(4.75f, 4.75f, 0f, false, false, 7.75f, 29f)
                horizontalLineTo(8f)
                close()
                moveTo(23f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.25f)
                arcTo(4.75f, 4.75f, 0f, false, true, 29f, 7.75f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 24.25f, 5f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 25f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 27f, 24.25f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(0.25f)
                arcTo(4.75f, 4.75f, 0f, false, true, 24.25f, 29f)
                horizontalLineTo(24f)
                close()
            }
        }.build()
        return _SquareHint32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHint32: ImageVector? = null

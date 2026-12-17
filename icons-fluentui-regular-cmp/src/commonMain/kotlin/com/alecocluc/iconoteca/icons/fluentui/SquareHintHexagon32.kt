package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareHintHexagon32: ImageVector
    get() {
        if (_SquareHintHexagon32 != null) {
            return _SquareHintHexagon32!!
        }
        _SquareHintHexagon32 = ImageVector.Builder(
            name = "SquareHintHexagon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(3f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(25f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveTo(8f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-0.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5f, 7.75f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(4.75f, 4.75f, 0f, false, true, 7.75f, 3f)
                horizontalLineTo(8f)
                close()
                moveToRelative(1f, 25f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.25f)
                arcTo(4.75f, 4.75f, 0f, false, true, 3f, 24.25f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7.75f, 27f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveTo(24f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 27f, 7.75f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(4.75f, 4.75f, 0f, false, false, 24.25f, 3f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-1f, 25f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(0.25f)
                arcTo(4.75f, 4.75f, 0f, false, false, 29f, 24.25f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 24.25f, 27f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveTo(11.38f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, -1f)
                horizontalLineToRelative(5.77f)
                arcToRelative(2f, 2f, 0f, false, true, 1.74f, 1f)
                lineToRelative(2.88f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2f)
                lineToRelative(-2.88f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, -1.74f, 1f)
                horizontalLineToRelative(-5.77f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -1f)
                lineToRelative(-2.89f, -5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2f)
                lineToRelative(2.89f, -5f)
                close()
                moveToRelative(7.5f, 1f)
                horizontalLineToRelative(-5.77f)
                lineToRelative(-2.88f, 5f)
                lineToRelative(2.88f, 5f)
                horizontalLineToRelative(5.77f)
                lineToRelative(2.89f, -5f)
                lineToRelative(-2.89f, -5f)
                close()
            }
        }.build()
        return _SquareHintHexagon32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHintHexagon32: ImageVector? = null

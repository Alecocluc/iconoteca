package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareHint24: ImageVector
    get() {
        if (_SquareHint24 != null) {
            return _SquareHint24!!
        }
        _SquareHint24 = ImageVector.Builder(
            name = "SquareHint24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(7.5f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcTo(3.5f, 3.5f, 0f, false, true, 21f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(-11f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                curveTo(5.67f, 5f, 5f, 5.67f, 5f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 3f)
                close()
                moveTo(4f, 16.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(7f, 2.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(2.5f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(3f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _SquareHint24!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHint24: ImageVector? = null

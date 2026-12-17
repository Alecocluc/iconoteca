package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareHint48: ImageVector
    get() {
        if (_SquareHint48 != null) {
            return _SquareHint48!!
        }
        _SquareHint48 = ImageVector.Builder(
            name = "SquareHint48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(42f, 21.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-22f, 19f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                close()
                moveToRelative(-11f, -19f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(5f, -14f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 6f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12.5f, 9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                close()
                moveTo(12.5f, 42f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9f, 35.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                close()
                moveTo(34f, 7.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 6.5f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, false, 35.5f, 9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 34f, 7.5f)
                close()
                moveTo(35.5f, 42f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -6.5f, 6.5f)
                close()
            }
        }.build()
        return _SquareHint48!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHint48: ImageVector? = null

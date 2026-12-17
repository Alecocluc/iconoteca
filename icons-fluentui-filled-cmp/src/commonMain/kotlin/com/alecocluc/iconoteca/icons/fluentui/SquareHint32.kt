package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareHint32: ImageVector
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
                moveTo(14.25f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(0f, 23.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(13.5f, -7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
                moveTo(3f, 17.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(6f, -13.5f)
                curveTo(9f, 3.56f, 8.44f, 3f, 7.75f, 3f)
                arcTo(4.75f, 4.75f, 0f, false, false, 3f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                curveTo(8.44f, 5.5f, 9f, 4.94f, 9f, 4.25f)
                close()
                moveTo(7.75f, 29f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcTo(4.75f, 4.75f, 0f, false, false, 7.75f, 29f)
                close()
                moveTo(23f, 4.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                arcTo(4.75f, 4.75f, 0f, false, true, 29f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(24.25f, 29f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcTo(4.75f, 4.75f, 0f, false, true, 24.25f, 29f)
                close()
            }
        }.build()
        return _SquareHint32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHint32: ImageVector? = null

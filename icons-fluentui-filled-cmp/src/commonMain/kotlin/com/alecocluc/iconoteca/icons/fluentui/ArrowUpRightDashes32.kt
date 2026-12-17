package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRightDashes32: ImageVector
    get() {
        if (_ArrowUpRightDashes32 != null) {
            return _ArrowUpRightDashes32!!
        }
        _ArrowUpRightDashes32 = ImageVector.Builder(
            name = "ArrowUpRightDashes32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.48f)
                lineToRelative(-3.36f, 3.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(3.37f, -3.36f)
                verticalLineToRelative(9.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(4.25f)
                curveTo(29f, 3.56f, 28.44f, 3f, 27.75f, 3f)
                horizontalLineToRelative(-12.5f)
                close()
                moveToRelative(-4.62f, 20.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(5.5f, -5.5f)
                close()
                moveToRelative(9f, -10.76f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRightDashes32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDashes32: ImageVector? = null

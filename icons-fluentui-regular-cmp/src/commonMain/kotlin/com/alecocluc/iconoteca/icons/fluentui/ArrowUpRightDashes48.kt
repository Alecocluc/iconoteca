package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRightDashes48: ImageVector
    get() {
        if (_ArrowUpRightDashes48 != null) {
            return _ArrowUpRightDashes48!!
        }
        _ArrowUpRightDashes48 = ImageVector.Builder(
            name = "ArrowUpRightDashes48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.48f)
                lineToRelative(-7.36f, 7.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(7.37f, -7.36f)
                verticalLineToRelative(15.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(7.25f)
                curveTo(42f, 6.56f, 41.44f, 6f, 40.75f, 6f)
                horizontalLineToRelative(-18.5f)
                close()
                moveToRelative(-5.62f, 27.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-8.5f, 8.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(8.5f, -8.5f)
                close()
                moveToRelative(12f, -13.76f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-8.5f, 8.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(8.5f, -8.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRightDashes48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDashes48: ImageVector? = null

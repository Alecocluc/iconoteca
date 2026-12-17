package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRightDashes32: ImageVector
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
                moveTo(15f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10.59f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(27f, 6.42f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(15f)
                close()
                moveToRelative(-3.8f, 19.2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-6.5f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.4f)
                lineToRelative(6.5f, -6.5f)
                close()
                moveToRelative(8f, -9.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRightDashes32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDashes32: ImageVector? = null

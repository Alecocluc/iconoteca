package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRightDashes28: ImageVector
    get() {
        if (_ArrowUpRightDashes28 != null) {
            return _ArrowUpRightDashes28!!
        }
        _ArrowUpRightDashes28 = ImageVector.Builder(
            name = "ArrowUpRightDashes28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8.59f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(23f, 6.42f)
                verticalLineTo(15f)
                close()
                moveTo(8.7f, 20.7f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, -1.4f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.4f)
                lineToRelative(4f, -4f)
                close()
                moveToRelative(7f, -8.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRightDashes28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDashes28: ImageVector? = null

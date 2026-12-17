package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRightDashes24: ImageVector
    get() {
        if (_ArrowUpRightDashes24 != null) {
            return _ArrowUpRightDashes24!!
        }
        _ArrowUpRightDashes24 = ImageVector.Builder(
            name = "ArrowUpRightDashes24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6.59f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(19f, 6.42f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(2.7f, 8.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.4f)
                lineToRelative(3f, -3f)
                close()
                moveToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, -1.4f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.4f)
                lineToRelative(3f, -3f)
                close()
            }
        }.build()
        return _ArrowUpRightDashes24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDashes24: ImageVector? = null

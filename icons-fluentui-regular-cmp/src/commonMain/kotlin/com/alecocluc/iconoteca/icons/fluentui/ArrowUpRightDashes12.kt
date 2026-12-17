package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRightDashes12: ImageVector
    get() {
        if (_ArrowUpRightDashes12 != null) {
            return _ArrowUpRightDashes12!!
        }
        _ArrowUpRightDashes12 = ImageVector.Builder(
            name = "ArrowUpRightDashes12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(4.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.82f)
                lineTo(7.15f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(10f, 2.71f)
                verticalLineTo(7.5f)
                close()
                moveTo(6.35f, 6.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                close()
            }
        }.build()
        return _ArrowUpRightDashes12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDashes12: ImageVector? = null

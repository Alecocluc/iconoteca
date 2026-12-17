package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrending24: ImageVector
    get() {
        if (_ArrowTrending24 != null) {
            return _ArrowTrending24!!
        }
        _ArrowTrending24 = ImageVector.Builder(
            name = "ArrowTrending24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5.5f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineToRelative(7.12f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(8.9f)
                lineToRelative(-7.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.31f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                lineTo(9f, 13.9f)
                lineToRelative(-5.28f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineTo(12f, 14.1f)
                lineToRelative(6.58f, -6.59f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -0.99f, -0.88f)
                verticalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(21f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _ArrowTrending24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrending24: ImageVector? = null

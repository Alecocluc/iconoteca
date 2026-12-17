package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpLeft24: ImageVector
    get() {
        if (_ArrowUpLeft24 != null) {
            return _ArrowUpLeft24!!
        }
        _ArrowUpLeft24 = ImageVector.Builder(
            name = "ArrowUpLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.58f)
                lineToRelative(15.2f, 15.2f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -1.08f, 1.08f)
                lineTo(4.5f, 5.58f)
                verticalLineToRelative(7.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _ArrowUpLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLeft24: ImageVector? = null

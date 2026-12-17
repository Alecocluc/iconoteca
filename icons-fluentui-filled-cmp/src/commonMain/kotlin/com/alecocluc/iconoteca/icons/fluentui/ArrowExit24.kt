package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExit24: ImageVector
    get() {
        if (_ArrowExit24 != null) {
            return _ArrowExit24!!
        }
        _ArrowExit24 = ImageVector.Builder(
            name = "ArrowExit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 6.5f)
                verticalLineToRelative(11f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 21f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.5f)
                verticalLineToRelative(-11f)
                curveTo(5f, 5.67f, 5.67f, 5f, 6.5f, 5f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(11.2f, 4.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineToRelative(2.29f, 2.3f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9.59f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-4f, -4f)
                close()
            }
        }.build()
        return _ArrowExit24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExit24: ImageVector? = null

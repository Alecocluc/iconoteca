package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle516: ImageVector
    get() {
        if (_NumberCircle516 != null) {
            return _NumberCircle516!!
        }
        _NumberCircle516 = ImageVector.Builder(
            name = "NumberCircle516",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcTo(7f, 7f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(6.44f, -2f)
                horizontalLineToRelative(1.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.44f)
                lineToRelative(-0.24f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.56f)
                arcTo(37.45f, 37.45f, 0f, false, true, 8.1f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.16f, 1.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0.52f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 2.25f, -3.38f)
                arcToRelative(9.92f, 9.92f, 0f, false, false, -0.9f, -0.02f)
                horizontalLineToRelative(-0.1f)
                lineToRelative(0.12f, -1f)
                close()
            }
        }.build()
        return _NumberCircle516!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle516: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CatchUp20: ImageVector
    get() {
        if (_CatchUp20 != null) {
            return _CatchUp20!!
        }
        _CatchUp20 = ImageVector.Builder(
            name = "CatchUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.45f, 7.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.91f, 0.04f)
                lineToRelative(2.35f, 5.76f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.73f, 0.11f)
                lineToRelative(1.23f, -2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, -0.28f)
                horizontalLineToRelative(0.98f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-0.98f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.33f, 0.82f)
                lineToRelative(-1.23f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, -0.03f)
                lineTo(9.29f, 6.93f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.73f, -0.11f)
                lineToRelative(-1.23f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, 0.28f)
                horizontalLineTo(3.9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.98f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.33f, -0.82f)
                lineToRelative(1.23f, -2.4f)
                close()
            }
        }.build()
        return _CatchUp20!!
    }

@Suppress("ObjectPropertyName")
private var _CatchUp20: ImageVector? = null

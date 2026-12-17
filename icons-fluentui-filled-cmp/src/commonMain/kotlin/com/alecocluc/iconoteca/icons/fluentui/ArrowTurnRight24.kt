package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnRight24: ImageVector
    get() {
        if (_ArrowTurnRight24 != null) {
            return _ArrowTurnRight24!!
        }
        _ArrowTurnRight24 = ImageVector.Builder(
            name = "ArrowTurnRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.46f, 3.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.4f)
                lineToRelative(2.3f, 2.3f)
                horizontalLineTo(10.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6f, 11.5f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 9f)
                horizontalLineToRelative(7.34f)
                lineToRelative(-2.8f, 2.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(4.25f, -4.24f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineTo(16.46f, 3.3f)
                close()
            }
        }.build()
        return _ArrowTurnRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRight24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRotateClockwise20: ImageVector
    get() {
        if (_ArrowRotateClockwise20 != null) {
            return _ArrowRotateClockwise20!!
        }
        _ArrowRotateClockwise20 = ImageVector.Builder(
            name = "ArrowRotateClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 3.5f, 10f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 12.66f, 6.5f)
                horizontalLineToRelative(1.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.23f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10f, 3.5f)
                close()
                moveToRelative(2.5f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(11f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _ArrowRotateClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateClockwise20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BowlChopsticks20: ImageVector
    get() {
        if (_BowlChopsticks20 != null) {
            return _BowlChopsticks20!!
        }
        _BowlChopsticks20 = ImageVector.Builder(
            name = "BowlChopsticks20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.93f, 2.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0.52f)
                lineTo(7.91f, 9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5.41f)
                lineTo(7.93f, 2.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0.52f)
                lineTo(10.91f, 9f)
                horizontalLineTo(9.1f)
                lineTo(4.93f, 2.24f)
                close()
                moveTo(3.29f, 12f)
                arcTo(7f, 7f, 0f, false, true, 3f, 10f)
                horizontalLineToRelative(14f)
                arcToRelative(7f, 7f, 0f, false, true, -0.29f, 2f)
                horizontalLineTo(3.29f)
                close()
                moveToRelative(0.38f, 1f)
                horizontalLineToRelative(12.66f)
                arcToRelative(7f, 7f, 0f, false, true, -12.66f, 0f)
                close()
            }
        }.build()
        return _BowlChopsticks20!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks20: ImageVector? = null

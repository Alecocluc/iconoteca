package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BowlChopsticks16: ImageVector
    get() {
        if (_BowlChopsticks16 != null) {
            return _BowlChopsticks16!!
        }
        _BowlChopsticks16 = ImageVector.Builder(
            name = "BowlChopsticks16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.73f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.15f)
                lineTo(7.08f, 7f)
                horizontalLineToRelative(1.82f)
                lineTo(5.58f, 1.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, -0.54f)
                lineTo(10.1f, 7f)
                horizontalLineToRelative(4.44f)
                curveToRelative(0.26f, 0f, 0.47f, 0.21f, 0.47f, 0.47f)
                verticalLineTo(8f)
                arcToRelative(7f, 7f, 0f, false, true, -0.29f, 2f)
                horizontalLineTo(1.29f)
                arcTo(7f, 7f, 0f, false, true, 1f, 8f)
                verticalLineToRelative(-0.53f)
                curveToRelative(0f, -0.26f, 0.21f, -0.47f, 0.47f, -0.47f)
                horizontalLineToRelative(4.44f)
                lineTo(2.58f, 1.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.7f)
                close()
                moveTo(8f, 15f)
                arcToRelative(7f, 7f, 0f, false, true, -6.33f, -4f)
                horizontalLineToRelative(12.66f)
                arcTo(7f, 7f, 0f, false, true, 8f, 15f)
                close()
            }
        }.build()
        return _BowlChopsticks16!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks16: ImageVector? = null

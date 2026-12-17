package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BowlChopsticks16: ImageVector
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
                horizontalLineToRelative(4.41f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                arcTo(7f, 7f, 0f, true, true, 1f, 8f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.4f)
                lineTo(2.59f, 1.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.7f)
                close()
                moveTo(2.34f, 10f)
                horizontalLineToRelative(11.32f)
                arcTo(6f, 6f, 0f, false, false, 14f, 8f)
                horizontalLineTo(2f)
                arcToRelative(6f, 6f, 0f, false, false, 0.34f, 2f)
                close()
                moveToRelative(0.46f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, 10.4f, 0f)
                horizontalLineTo(2.8f)
                close()
            }
        }.build()
        return _BowlChopsticks16!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks16: ImageVector? = null

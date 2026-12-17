package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BowlChopsticks28: ImageVector
    get() {
        if (_BowlChopsticks28 != null) {
            return _BowlChopsticks28!!
        }
        _BowlChopsticks28 = ImageVector.Builder(
            name = "BowlChopsticks28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.39f, 2.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, 0.8f)
                lineTo(11.3f, 13f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(14f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.18f)
                lineTo(11.4f, 2.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, 0.8f)
                lineTo(16.3f, 13f)
                horizontalLineToRelative(-3.23f)
                lineTo(6.4f, 2.35f)
                close()
                moveToRelative(10.87f, 12.18f)
                lineToRelative(0.06f, -0.03f)
                horizontalLineToRelative(7.17f)
                curveToRelative(-0.04f, 0.86f, -0.19f, 1.7f, -0.42f, 2.5f)
                horizontalLineTo(3.93f)
                curveToRelative(-0.23f, -0.8f, -0.38f, -1.64f, -0.42f, -2.5f)
                horizontalLineToRelative(8.73f)
                lineToRelative(0.02f, 0.03f)
                lineToRelative(0.06f, -0.03f)
                horizontalLineToRelative(4.92f)
                lineToRelative(0.02f, 0.03f)
                close()
                moveToRelative(6.23f, 3.97f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -18.98f, 0f)
                horizontalLineToRelative(18.98f)
                close()
            }
        }.build()
        return _BowlChopsticks28!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks28: ImageVector? = null

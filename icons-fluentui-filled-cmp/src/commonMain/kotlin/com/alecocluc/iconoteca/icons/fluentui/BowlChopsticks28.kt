package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BowlChopsticks28: ImageVector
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
                moveTo(5.35f, 2.11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 0.24f)
                lineTo(13.07f, 13f)
                horizontalLineToRelative(3.23f)
                lineToRelative(-6.19f, -9.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, -0.8f)
                lineTo(18.07f, 13f)
                horizontalLineToRelative(7.27f)
                curveToRelative(0.36f, 0f, 0.66f, 0.3f, 0.66f, 0.66f)
                verticalLineTo(14f)
                curveToRelative(0f, 1.04f, -0.13f, 2.04f, -0.38f, 3f)
                horizontalLineTo(2.38f)
                curveToRelative(-0.25f, -0.96f, -0.38f, -1.96f, -0.38f, -3f)
                verticalLineToRelative(-0.34f)
                curveToRelative(0f, -0.36f, 0.3f, -0.66f, 0.66f, -0.66f)
                horizontalLineToRelative(8.64f)
                lineTo(5.11f, 3.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.24f, -1.04f)
                close()
                moveTo(2.87f, 18.5f)
                arcToRelative(12f, 12f, 0f, false, false, 22.26f, 0f)
                horizontalLineTo(2.87f)
                close()
            }
        }.build()
        return _BowlChopsticks28!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks28: ImageVector? = null

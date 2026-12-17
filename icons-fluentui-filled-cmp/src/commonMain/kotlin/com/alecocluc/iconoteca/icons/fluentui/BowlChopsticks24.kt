package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BowlChopsticks24: ImageVector
    get() {
        if (_BowlChopsticks24 != null) {
            return _BowlChopsticks24!!
        }
        _BowlChopsticks24 = ImageVector.Builder(
            name = "BowlChopsticks24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.38f, 2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, 0.28f)
                lineTo(11.37f, 11f)
                horizontalLineToRelative(2.26f)
                lineTo(9.1f, 3.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.3f, -0.74f)
                lineTo(15.37f, 11f)
                horizontalLineToRelative(5.93f)
                curveToRelative(0.39f, 0f, 0.7f, 0.31f, 0.7f, 0.7f)
                verticalLineToRelative(0.3f)
                arcToRelative(10f, 10f, 0f, false, true, -0.46f, 3f)
                horizontalLineTo(2.46f)
                arcTo(10f, 10f, 0f, false, true, 2f, 12f)
                verticalLineToRelative(-0.3f)
                curveToRelative(0f, -0.39f, 0.31f, -0.7f, 0.7f, -0.7f)
                horizontalLineToRelative(6.93f)
                lineTo(5.1f, 3.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.28f, -1.02f)
                close()
                moveTo(3.07f, 16.5f)
                arcToRelative(10f, 10f, 0f, false, false, 17.86f, 0f)
                horizontalLineTo(3.07f)
                close()
            }
        }.build()
        return _BowlChopsticks24!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks24: ImageVector? = null

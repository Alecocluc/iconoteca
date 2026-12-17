package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BowlChopsticks20: ImageVector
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
                moveTo(4.24f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.69f, 0.17f)
                lineTo(9.09f, 9f)
                horizontalLineToRelative(1.82f)
                lineTo(7.07f, 2.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.86f, -0.52f)
                lineTo(12.09f, 9f)
                horizontalLineToRelative(5.41f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.7f, -0.09f, 1.36f, -0.25f, 2f)
                horizontalLineTo(2.25f)
                arcTo(8.02f, 8.02f, 0f, false, true, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5.41f)
                lineTo(4.07f, 2.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.17f, -0.69f)
                close()
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, false, true, -7.42f, -5f)
                horizontalLineToRelative(14.84f)
                arcTo(8f, 8f, 0f, false, true, 10f, 18f)
                close()
            }
        }.build()
        return _BowlChopsticks20!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BowlChopsticks24: ImageVector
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
                moveTo(6.4f, 2.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, 0.74f)
                lineTo(9.63f, 11f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(12f)
                arcToRelative(10f, 10f, 0f, true, false, 20f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.88f)
                lineTo(10.4f, 2.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, 0.74f)
                lineTo(13.63f, 11f)
                horizontalLineToRelative(-2.26f)
                lineTo(6.4f, 2.38f)
                close()
                moveTo(4.79f, 16.5f)
                horizontalLineTo(19.2f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -14.42f, 0f)
                close()
                moveTo(4.04f, 15f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -0.53f, -2.5f)
                horizontalLineTo(20.5f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -0.53f, 2.5f)
                horizontalLineTo(4.04f)
                close()
            }
        }.build()
        return _BowlChopsticks24!!
    }

@Suppress("ObjectPropertyName")
private var _BowlChopsticks24: ImageVector? = null

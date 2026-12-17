package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnRight24: ImageVector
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
                moveTo(16.28f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(3.22f, 3.22f)
                horizontalLineToRelative(-7.69f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                verticalLineTo(20f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 20f)
                verticalLineToRelative(-8.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10.75f, 9f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-4.5f, -4.5f)
                close()
            }
        }.build()
        return _ArrowTurnRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRight24: ImageVector? = null

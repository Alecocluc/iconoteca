package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnUpDown48: ImageVector
    get() {
        if (_ArrowTurnUpDown48 != null) {
            return _ArrowTurnUpDown48!!
        }
        _ArrowTurnUpDown48 = ImageVector.Builder(
            name = "ArrowTurnUpDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.4f, 38.47f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.3f, -0.94f)
                lineTo(20.91f, 6.22f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.16f, 0f)
                lineToRelative(12.38f, 30.2f)
                lineToRelative(4.16f, -8.7f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.26f, 1.07f)
                lineToRelative(-5.5f, 11.5f)
                curveToRelative(-0.29f, 0.6f, -1f, 0.87f, -1.61f, 0.61f)
                lineToRelative(-12f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0.96f, -2.3f)
                lineToRelative(9.48f, 3.95f)
                lineTo(23f, 7.73f)
                lineTo(10.4f, 38.47f)
                close()
            }
        }.build()
        return _ArrowTurnUpDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnUpDown48: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnLeftDown48: ImageVector
    get() {
        if (_ArrowTurnLeftDown48 != null) {
            return _ArrowTurnLeftDown48!!
        }
        _ArrowTurnLeftDown48 = ImageVector.Builder(
            name = "ArrowTurnLeftDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.75f, 12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-18.5f)
                curveToRelative(-4f, 0f, -7.25f, 3.25f, -7.25f, 7.25f)
                verticalLineToRelative(18.17f)
                lineToRelative(-6.85f, -7.04f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.8f, 1.74f)
                lineToRelative(9.25f, 9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.8f, 0f)
                lineToRelative(9.25f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.8f, -1.74f)
                lineToRelative(-7.35f, 7.55f)
                verticalLineTo(17.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, -4.75f)
                horizontalLineToRelative(18.5f)
                close()
            }
        }.build()
        return _ArrowTurnLeftDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnLeftDown48: ImageVector? = null

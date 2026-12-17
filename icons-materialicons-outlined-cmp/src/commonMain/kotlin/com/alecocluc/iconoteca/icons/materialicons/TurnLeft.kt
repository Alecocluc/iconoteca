package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TurnLeft: ImageVector
    get() {
        if (_TurnLeft != null) {
            return _TurnLeft!!
        }
        _TurnLeft = ImageVector.Builder(
            name = "TurnLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.83f, 11f)
                lineToRelative(1.59f, 1.59f)
                lineTo(7f, 14f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(6.83f, 9f)
                horizontalLineTo(15f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-9f)
                horizontalLineTo(6.83f)
                close()
            }
        }.build()
        return _TurnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnLeft: ImageVector? = null

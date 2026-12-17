package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TurnRight: ImageVector
    get() {
        if (_TurnRight != null) {
            return _TurnRight!!
        }
        _TurnRight = ImageVector.Builder(
            name = "TurnRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.17f, 11f)
                lineToRelative(-1.59f, 1.59f)
                lineTo(17f, 14f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(17.17f, 9f)
                horizontalLineTo(9f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(8.17f)
                close()
            }
        }.build()
        return _TurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnRight: ImageVector? = null

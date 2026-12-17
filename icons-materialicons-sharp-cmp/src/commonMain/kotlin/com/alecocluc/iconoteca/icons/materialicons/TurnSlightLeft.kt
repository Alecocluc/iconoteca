package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.TurnSlightLeft: ImageVector
    get() {
        if (_TurnSlightLeft != null) {
            return _TurnSlightLeft!!
        }
        _TurnSlightLeft = ImageVector.Builder(
            name = "TurnSlightLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.66f, 6f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(5.66f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.41f)
                lineToRelative(5f, 5f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8.41f)
                lineTo(9.41f, 6f)
                close()
            }
        }.build()
        return _TurnSlightLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSlightLeft: ImageVector? = null

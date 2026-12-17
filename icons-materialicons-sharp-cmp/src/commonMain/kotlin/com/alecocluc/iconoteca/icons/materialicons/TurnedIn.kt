package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.TurnedIn: ImageVector
    get() {
        if (_TurnedIn != null) {
            return _TurnedIn!!
        }
        _TurnedIn = ImageVector.Builder(
            name = "TurnedIn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(18f)
                lineToRelative(7f, -3f)
                lineToRelative(7f, 3f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _TurnedIn!!
    }

@Suppress("ObjectPropertyName")
private var _TurnedIn: ImageVector? = null

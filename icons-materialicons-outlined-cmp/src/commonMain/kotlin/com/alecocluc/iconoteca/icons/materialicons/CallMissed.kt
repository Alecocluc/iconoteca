package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CallMissed: ImageVector
    get() {
        if (_CallMissed != null) {
            return _CallMissed!!
        }
        _CallMissed = ImageVector.Builder(
            name = "CallMissed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.59f, 7f)
                lineTo(12f, 14.59f)
                lineTo(6.41f, 9f)
                horizontalLineTo(11f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4.59f)
                lineToRelative(7f, 7f)
                lineToRelative(9f, -9f)
                lineTo(19.59f, 7f)
                close()
            }
        }.build()
        return _CallMissed!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissed: ImageVector? = null

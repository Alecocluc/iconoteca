package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CallMade: ImageVector
    get() {
        if (_CallMade != null) {
            return _CallMade!!
        }
        _CallMade = ImageVector.Builder(
            name = "CallMade",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6.59f)
                lineTo(4f, 18.59f)
                lineTo(5.41f, 20f)
                lineTo(17f, 8.41f)
                verticalLineTo(15f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _CallMade!!
    }

@Suppress("ObjectPropertyName")
private var _CallMade: ImageVector? = null

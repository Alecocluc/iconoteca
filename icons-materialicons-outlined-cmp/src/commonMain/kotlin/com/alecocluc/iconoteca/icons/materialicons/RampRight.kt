package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RampRight: ImageVector
    get() {
        if (_RampRight != null) {
            return _RampRight!!
        }
        _RampRight = ImageVector.Builder(
            name = "RampRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 21f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.83f)
                lineToRelative(1.59f, 1.59f)
                lineTo(16f, 7f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(11f, 6.83f)
                verticalLineTo(9f)
                curveToRelative(0f, 4.27f, -4.03f, 7.13f, -6f, 8.27f)
                lineToRelative(1.46f, 1.46f)
                curveTo(8.37f, 17.56f, 9.9f, 16.19f, 11f, 14.7f)
                verticalLineTo(21f)
                close()
            }
        }.build()
        return _RampRight!!
    }

@Suppress("ObjectPropertyName")
private var _RampRight: ImageVector? = null

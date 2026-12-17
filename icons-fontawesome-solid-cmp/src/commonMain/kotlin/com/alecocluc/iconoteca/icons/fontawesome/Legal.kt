package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Legal: ImageVector
    get() {
        if (_Legal != null) {
            return _Legal!!
        }
        _Legal = ImageVector.Builder(
            name = "Legal",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.6f, 153.4f)
                lineToRelative(-18.7f, -18.7f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineTo(265.6f, -25.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineTo(329.6f, -6.6f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineTo(214.9f, 153.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                close()
                moveTo(276f, 211.7f)
                lineToRelative(-31.4f, -31.4f)
                lineToRelative(112f, -112f)
                lineToRelative(119.4f, 119.4f)
                lineToRelative(-112f, 112f)
                lineToRelative(-31.4f, -31.4f)
                lineToRelative(-232f, 232f)
                curveToRelative(-15.6f, 15.6f, -40.9f, 15.6f, -56.6f, 0f)
                reflectiveCurveToRelative(-15.6f, -40.9f, 0f, -56.6f)
                lineToRelative(232f, -232f)
                close()
                moveTo(390.9f, 374.6f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineTo(505.6f, 214.6f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(18.7f, 18.7f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineTo(454.9f, 393.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-18.7f, -18.7f)
                close()
            }
        }.build()
        return _Legal!!
    }

@Suppress("ObjectPropertyName")
private var _Legal: ImageVector? = null

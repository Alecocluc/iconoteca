package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Exclamation: ImageVector
    get() {
        if (_Exclamation != null) {
            return _Exclamation!!
        }
        _Exclamation = ImageVector.Builder(
            name = "Exclamation",
            defaultWidth = 128.dp,
            defaultHeight = 512.dp,
            viewportWidth = 128f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 432f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                reflectiveCurveToRelative(-17.9f, 40f, -40f, 40f)
                reflectiveCurveToRelative(-40f, -17.9f, -40f, -40f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                close()
                moveTo(64f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                curveToRelative(0f, 0.6f, 0f, 1.1f, 0f, 1.7f)
                lineToRelative(-16f, 304f)
                curveToRelative(-0.9f, 17f, -15f, 30.3f, -32f, 30.3f)
                reflectiveCurveTo(33f, 370.7f, 32f, 353.7f)
                lineTo(16f, 49.7f)
                curveToRelative(0f, -0.6f, 0f, -1.1f, 0f, -1.7f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
            }
        }.build()
        return _Exclamation!!
    }

@Suppress("ObjectPropertyName")
private var _Exclamation: ImageVector? = null

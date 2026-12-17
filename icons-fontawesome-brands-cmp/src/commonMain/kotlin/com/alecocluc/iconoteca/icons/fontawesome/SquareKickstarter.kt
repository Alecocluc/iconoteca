package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareKickstarter: ImageVector
    get() {
        if (_SquareKickstarter != null) {
            return _SquareKickstarter!!
        }
        _SquareKickstarter = ImageVector.Builder(
            name = "SquareKickstarter",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(320.8f, 233f)
                lineToRelative(-23.3f, 23.1f)
                lineToRelative(23.3f, 22.9f)
                curveToRelative(24.1f, 23.9f, 24.1f, 63f, 0f, 86.9f)
                reflectiveCurveToRelative(-63.4f, 23.9f, -87.6f, 0f)
                lineToRelative(-8.5f, -8.4f)
                curveToRelative(-11.3f, 16f, -29.7f, 26.5f, -50.9f, 26.5f)
                curveToRelative(-34.1f, 0f, -61.9f, -27.5f, -61.9f, -61.4f)
                lineToRelative(0f, -133.2f)
                curveToRelative(0f, -33.8f, 27.7f, -61.4f, 61.9f, -61.4f)
                curveToRelative(21.1f, 0f, 39.6f, 10.5f, 50.9f, 26.5f)
                lineToRelative(8.5f, -8.4f)
                curveToRelative(24.1f, -23.9f, 63.4f, -23.9f, 87.6f, 0f)
                reflectiveCurveToRelative(24.1f, 63f, 0f, 86.9f)
                close()
            }
        }.build()
        return _SquareKickstarter!!
    }

@Suppress("ObjectPropertyName")
private var _SquareKickstarter: ImageVector? = null

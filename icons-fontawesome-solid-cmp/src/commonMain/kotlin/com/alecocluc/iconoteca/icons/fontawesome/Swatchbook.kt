package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Swatchbook: ImageVector
    get() {
        if (_Swatchbook != null) {
            return _Swatchbook!!
        }
        _Swatchbook = ImageVector.Builder(
            name = "Swatchbook",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 48f)
                curveTo(0f, 21.5f, 21.5f, 0f, 48f, 0f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 368f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                reflectiveCurveTo(0f, 469f, 0f, 416f)
                lineTo(0f, 48f)
                close()
                moveTo(240f, 409.6f)
                lineToRelative(0f, -271.5f)
                lineToRelative(48.1f, -48.1f)
                curveToRelative(18.7f, -18.7f, 49.1f, -18.7f, 67.9f, 0f)
                lineToRelative(67.9f, 67.9f)
                curveToRelative(18.7f, 18.7f, 18.7f, 49.1f, 0f, 67.9f)
                lineTo(240f, 409.6f)
                close()
                moveTo(205.5f, 512f)
                lineToRelative(192f, -192f)
                lineToRelative(66.6f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-258.5f, 0f)
                close()
                moveTo(80f, 64f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(80f, 64f)
                close()
                moveTo(64f, 208f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                close()
                moveTo(96f, 440f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _Swatchbook!!
    }

@Suppress("ObjectPropertyName")
private var _Swatchbook: ImageVector? = null

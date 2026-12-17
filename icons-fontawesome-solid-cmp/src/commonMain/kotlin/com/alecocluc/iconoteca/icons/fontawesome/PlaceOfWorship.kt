package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaceOfWorship: ImageVector
    get() {
        if (_PlaceOfWorship != null) {
            return _PlaceOfWorship!!
        }
        _PlaceOfWorship = ImageVector.Builder(
            name = "PlaceOfWorship",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 79f)
                lineToRelative(0f, 81f)
                lineToRelative(-44.8f, 33.6f)
                curveTo(103.1f, 202.7f, 96f, 216.9f, 96f, 232f)
                lineToRelative(0f, 40f)
                lineToRelative(-60.6f, 30.3f)
                curveTo(13.7f, 313.2f, 0f, 335.3f, 0f, 359.6f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                curveToRelative(74.7f, 0f, 85.4f, 0f, 320f, 0f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -88.4f)
                curveToRelative(0f, -24.2f, -13.7f, -46.4f, -35.4f, -57.2f)
                lineTo(416f, 272f)
                lineTo(416f, 232f)
                curveToRelative(0f, -15.1f, -7.1f, -29.3f, -19.2f, -38.4f)
                lineTo(352f, 160f)
                lineTo(352f, 79f)
                curveToRelative(0f, -9.5f, -4.2f, -18.5f, -11.5f, -24.6f)
                lineTo(271.4f, -3.2f)
                curveToRelative(-8.9f, -7.4f, -21.8f, -7.4f, -30.7f, 0f)
                lineTo(171.5f, 54.4f)
                curveTo(164.2f, 60.5f, 160f, 69.5f, 160f, 79f)
                close()
                moveToRelative(96f, 241f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 80f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                close()
            }
        }.build()
        return _PlaceOfWorship!!
    }

@Suppress("ObjectPropertyName")
private var _PlaceOfWorship: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SpellCheck: ImageVector
    get() {
        if (_SpellCheck != null) {
            return _SpellCheck!!
        }
        _SpellCheck = ImageVector.Builder(
            name = "SpellCheck",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 32f)
                curveToRelative(-48.6f, 0f, -88f, 39.4f, -88f, 88f)
                lineToRelative(0f, 168f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -168f)
                curveToRelative(0f, -48.6f, -39.4f, -88f, -88f, -88f)
                lineToRelative(-16f, 0f)
                close()
                moveToRelative(40f, 128f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(16f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                close()
                moveTo(304f, 32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(72f, 0f)
                curveToRelative(48.6f, 0f, 88f, -39.4f, 88f, -88f)
                curveToRelative(0f, -23.6f, -9.3f, -45f, -24.4f, -60.8f)
                curveToRelative(10.3f, -14.4f, 16.4f, -32.1f, 16.4f, -51.2f)
                curveToRelative(0f, -48.6f, -39.4f, -88f, -88f, -88f)
                lineToRelative(-64f, 0f)
                close()
                moveToRelative(64f, 112f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                close()
                moveTo(336f, 256f)
                lineToRelative(0f, -48f)
                lineToRelative(40f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-40f, 0f)
                close()
                moveToRelative(233f, 84f)
                curveToRelative(11f, -13.8f, 8.8f, -33.9f, -5f, -45f)
                reflectiveCurveToRelative(-33.9f, -8.8f, -45f, 5f)
                lineToRelative(-105.7f, 132.1f)
                lineToRelative(-38.7f, -38.7f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(64f, 64f)
                curveToRelative(6.4f, 6.4f, 15.3f, 9.8f, 24.4f, 9.3f)
                reflectiveCurveToRelative(17.5f, -4.9f, 23.2f, -12f)
                lineTo(569f, 340f)
                close()
            }
        }.build()
        return _SpellCheck!!
    }

@Suppress("ObjectPropertyName")
private var _SpellCheck: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WalkieTalkie: ImageVector
    get() {
        if (_WalkieTalkie != null) {
            return _WalkieTalkie!!
        }
        _WalkieTalkie = ImageVector.Builder(
            name = "WalkieTalkie",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, -32f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 72f)
                lineToRelative(48f, 0f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(16f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 160.9f)
                curveToRelative(0f, 9.9f, -2.3f, 19.7f, -6.8f, 28.6f)
                lineToRelative(-20.2f, 40.4f)
                curveToRelative(-3.3f, 6.7f, -5.1f, 14f, -5.1f, 21.5f)
                lineToRelative(0f, 84.7f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(96f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -84.7f)
                curveToRelative(0f, -7.5f, -1.7f, -14.8f, -5.1f, -21.5f)
                lineTo(6.8f, 301.5f)
                curveTo(2.3f, 292.6f, 0f, 282.8f, 0f, 272.9f)
                lineTo(0f, 112f)
                curveTo(0f, 85.5f, 21.5f, 64f, 48f, 64f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, -72f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(32f, 176f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-144f, 0f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-144f, 0f)
                close()
            }
        }.build()
        return _WalkieTalkie!!
    }

@Suppress("ObjectPropertyName")
private var _WalkieTalkie: ImageVector? = null

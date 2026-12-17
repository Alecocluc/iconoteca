package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SuitcaseRolling: ImageVector
    get() {
        if (_SuitcaseRolling != null) {
            return _SuitcaseRolling!!
        }
        _SuitcaseRolling = ImageVector.Builder(
            name = "SuitcaseRolling",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 24f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                lineToRelative(80f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                lineToRelative(0f, 72f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -72f)
                close()
                moveTo(320f, 96f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -72f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                lineToRelative(-80f, 0f)
                curveTo(121.1f, -32f, 96f, -6.9f, 96f, 24f)
                lineToRelative(0f, 72f)
                lineToRelative(-32f, 0f)
                curveTo(28.7f, 96f, 0f, 124.7f, 0f, 160f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(128f, 0f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -288f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                close()
                moveTo(120f, 208f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(0f, 128f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _SuitcaseRolling!!
    }

@Suppress("ObjectPropertyName")
private var _SuitcaseRolling: ImageVector? = null

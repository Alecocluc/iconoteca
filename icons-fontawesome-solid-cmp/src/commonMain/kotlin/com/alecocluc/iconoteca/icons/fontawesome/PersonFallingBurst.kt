package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonFallingBurst: ImageVector
    get() {
        if (_PersonFallingBurst != null) {
            return _PersonFallingBurst!!
        }
        _PersonFallingBurst = ImageVector.Builder(
            name = "PersonFallingBurst",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 5.4f)
                curveToRelative(0f, 55.2f, -23.7f, 107f, -63.9f, 143.1f)
                lineToRelative(62.9f, 75.5f)
                lineToRelative(89f, 0f)
                curveToRelative(15.1f, 0f, 29.3f, 7.1f, 38.4f, 19.2f)
                lineToRelative(43.2f, 57.6f)
                curveToRelative(10.6f, 14.1f, 7.7f, 34.2f, -6.4f, 44.8f)
                reflectiveCurveToRelative(-34.2f, 7.7f, -44.8f, -6.4f)
                lineTo(368f, 320f)
                lineTo(263.2f, 320f)
                lineTo(376.8f, 459.8f)
                curveToRelative(11.1f, 13.7f, 9.1f, 33.9f, -4.7f, 45f)
                reflectiveCurveToRelative(-33.9f, 9.1f, -45f, -4.7f)
                lineTo(137.4f, 266.6f)
                curveToRelative(-6.1f, 15f, -9.4f, 31.3f, -9.4f, 48f)
                lineToRelative(0f, 69.4f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -69.4f)
                curveToRelative(0f, -67.4f, 35.4f, -129.9f, 93.2f, -164.6f)
                lineToRelative(4.6f, -2.8f)
                curveTo(200.4f, 124f, 224f, 82.4f, 224f, 37.4f)
                lineToRelative(0f, -5.4f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(16f, 88f)
                arcTo(56f, 56f, 0f, true, true, 128f, 88f)
                arcTo(56f, 56f, 0f, true, true, 16f, 88f)
                close()
                moveToRelative(376f, -7.9f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 48f)
                close()
                moveToRelative(104f, 152f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-48f, 0f)
                close()
                moveToRelative(-54.5f, -97.5f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(33.9f, -33.9f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-33.9f, 33.9f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                close()
            }
        }.build()
        return _PersonFallingBurst!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFallingBurst: ImageVector? = null

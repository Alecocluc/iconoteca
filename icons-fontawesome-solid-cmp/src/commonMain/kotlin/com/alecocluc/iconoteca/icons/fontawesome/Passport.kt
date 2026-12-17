package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Passport: ImageVector
    get() {
        if (_Passport != null) {
            return _Passport!!
        }
        _Passport = ImageVector.Builder(
            name = "Passport",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveTo(96f, 408f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveTo(278.6f, 208f)
                curveToRelative(-4.8f, 26.4f, -21.5f, 48.7f, -44.2f, 61.2f)
                curveToRelative(6.7f, -17f, 11.2f, -38f, 12.6f, -61.2f)
                lineToRelative(31.6f, 0f)
                close()
                moveToRelative(-173.1f, 0f)
                lineToRelative(31.6f, 0f)
                curveToRelative(1.4f, 23.1f, 6f, 44.2f, 12.6f, 61.2f)
                curveToRelative(-22.7f, -12.5f, -39.4f, -34.8f, -44.2f, -61.2f)
                close()
                moveToRelative(76.4f, 55f)
                curveToRelative(-6.2f, -13.4f, -11.1f, -32.5f, -12.7f, -55f)
                lineToRelative(45.8f, 0f)
                curveToRelative(-1.6f, 22.5f, -6.5f, 41.6f, -12.7f, 55f)
                curveToRelative(-4.5f, 9.6f, -8.2f, 13.8f, -10.2f, 15.5f)
                curveToRelative(-2f, -1.7f, -5.7f, -5.8f, -10.2f, -15.5f)
                close()
                moveToRelative(0f, -142f)
                curveToRelative(4.5f, -9.6f, 8.2f, -13.8f, 10.2f, -15.5f)
                curveToRelative(2f, 1.7f, 5.7f, 5.8f, 10.2f, 15.5f)
                curveToRelative(6.2f, 13.4f, 11.1f, 32.5f, 12.7f, 55f)
                lineToRelative(-45.8f, 0f)
                curveToRelative(1.6f, -22.5f, 6.5f, -41.6f, 12.7f, -55f)
                close()
                moveToRelative(96.7f, 55f)
                lineTo(247f, 176f)
                curveToRelative(-1.4f, -23.1f, -6f, -44.2f, -12.6f, -61.2f)
                curveToRelative(22.7f, 12.5f, 39.4f, 34.8f, 44.2f, 61.2f)
                close()
                moveTo(137f, 176f)
                lineToRelative(-31.6f, 0f)
                curveToRelative(4.8f, -26.4f, 21.5f, -48.7f, 44.2f, -61.2f)
                curveToRelative(-6.7f, 17f, -11.2f, 38f, -12.6f, 61.2f)
                close()
                moveToRelative(183f, 16f)
                arcToRelative(128f, 128f, 0f, true, false, -256f, 0f)
                arcToRelative(128f, 128f, 0f, true, false, 256f, 0f)
                close()
            }
        }.build()
        return _Passport!!
    }

@Suppress("ObjectPropertyName")
private var _Passport: ImageVector? = null

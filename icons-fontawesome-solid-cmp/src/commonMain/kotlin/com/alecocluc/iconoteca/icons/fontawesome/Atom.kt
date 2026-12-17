package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Atom: ImageVector
    get() {
        if (_Atom != null) {
            return _Atom!!
        }
        _Atom = ImageVector.Builder(
            name = "Atom",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 398.8f)
                curveToRelative(-11.8f, 5.1f, -23.4f, 9.7f, -34.9f, 13.5f)
                curveToRelative(16.7f, 33.8f, 31f, 35.7f, 34.9f, 35.7f)
                reflectiveCurveToRelative(18.1f, -1.9f, 34.9f, -35.7f)
                curveToRelative(-11.4f, -3.9f, -23.1f, -8.4f, -34.9f, -13.5f)
                close()
                moveTo(414f, 256f)
                curveToRelative(33f, 45.2f, 44.3f, 90.9f, 23.6f, 128f)
                curveToRelative(-20.2f, 36.3f, -62.5f, 49.3f, -115.2f, 43.2f)
                curveToRelative(-22f, 52.1f, -55.7f, 84.8f, -98.4f, 84.8f)
                reflectiveCurveToRelative(-76.4f, -32.7f, -98.4f, -84.8f)
                curveTo(72.9f, 433.3f, 30.6f, 420.3f, 10.4f, 384f)
                curveTo(-10.3f, 346.9f, 1f, 301.2f, 34f, 256f)
                curveTo(1f, 210.8f, -10.3f, 165.1f, 10.4f, 128f)
                curveTo(30.6f, 91.7f, 72.9f, 78.7f, 125.6f, 84.8f)
                curveTo(147.6f, 32.7f, 181.2f, 0f, 224f, 0f)
                reflectiveCurveToRelative(76.4f, 32.7f, 98.4f, 84.8f)
                curveToRelative(52.7f, -6.1f, 95f, 6.8f, 115.2f, 43.2f)
                curveToRelative(20.7f, 37.1f, 9.4f, 82.8f, -23.6f, 128f)
                close()
                moveToRelative(-65.8f, 67.4f)
                curveToRelative(-1.7f, 14.2f, -3.9f, 28f, -6.7f, 41.2f)
                curveToRelative(31.8f, 1.4f, 38.6f, -8.7f, 40.2f, -11.7f)
                curveToRelative(2.3f, -4.2f, 7f, -17.9f, -11.9f, -48.1f)
                curveToRelative(-6.8f, 6.3f, -14f, 12.5f, -21.6f, 18.6f)
                close()
                moveToRelative(-6.7f, -175.9f)
                curveToRelative(2.8f, 13.1f, 5f, 26.9f, 6.7f, 41.2f)
                curveToRelative(7.6f, 6.1f, 14.8f, 12.3f, 21.6f, 18.6f)
                curveToRelative(18.9f, -30.2f, 14.2f, -44f, 11.9f, -48.1f)
                curveToRelative(-1.6f, -2.9f, -8.4f, -13f, -40.2f, -11.7f)
                close()
                moveTo(258.9f, 99.7f)
                curveTo(242.1f, 65.9f, 227.9f, 64f, 224f, 64f)
                reflectiveCurveToRelative(-18.1f, 1.9f, -34.9f, 35.7f)
                curveToRelative(11.4f, 3.9f, 23.1f, 8.4f, 34.9f, 13.5f)
                curveToRelative(11.8f, -5.1f, 23.4f, -9.7f, 34.9f, -13.5f)
                close()
                moveToRelative(-159f, 88.9f)
                curveToRelative(1.7f, -14.3f, 3.9f, -28f, 6.7f, -41.2f)
                curveToRelative(-31.8f, -1.4f, -38.6f, 8.7f, -40.2f, 11.7f)
                curveToRelative(-2.3f, 4.2f, -7f, 17.9f, 11.9f, 48.1f)
                curveToRelative(6.8f, -6.3f, 14f, -12.5f, 21.6f, -18.6f)
                close()
                moveTo(78.2f, 304.8f)
                curveToRelative(-18.9f, 30.2f, -14.2f, 44f, -11.9f, 48.1f)
                curveToRelative(1.6f, 2.9f, 8.4f, 13f, 40.2f, 11.7f)
                curveToRelative(-2.8f, -13.1f, -5f, -26.9f, -6.7f, -41.2f)
                curveToRelative(-7.6f, -6.1f, -14.8f, -12.3f, -21.6f, -18.6f)
                close()
                moveTo(304f, 256f)
                arcToRelative(80f, 80f, 0f, true, false, -160f, 0f)
                arcToRelative(80f, 80f, 0f, true, false, 160f, 0f)
                close()
                moveToRelative(-80f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _Atom!!
    }

@Suppress("ObjectPropertyName")
private var _Atom: ImageVector? = null

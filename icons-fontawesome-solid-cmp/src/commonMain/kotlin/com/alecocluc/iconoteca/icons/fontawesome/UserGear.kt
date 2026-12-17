package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserGear: ImageVector
    get() {
        if (_UserGear != null) {
            return _UserGear!!
        }
        _UserGear = ImageVector.Builder(
            name = "UserGear",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256.5f, 8f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                close()
                moveTo(226.7f, 304f)
                lineToRelative(59.4f, 0f)
                lineToRelative(1.5f, 0f)
                curveToRelative(-12.9f, 26.8f, -7.8f, 58.2f, 11.5f, 79.5f)
                curveToRelative(-20.2f, 22.3f, -24.8f, 55.8f, -9.4f, 83.4f)
                lineToRelative(22.5f, 40.4f)
                curveToRelative(0.9f, 1.6f, 1.9f, 3.2f, 2.9f, 4.7f)
                lineToRelative(-237f, 0f)
                curveToRelative(-16.4f, 0f, -29.7f, -13.3f, -29.7f, -29.7f)
                curveToRelative(0f, -98.5f, 79.8f, -178.3f, 178.3f, -178.3f)
                close()
                moveToRelative(205.9f, -56.4f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 6.1f)
                curveToRelative(0f, 18.9f, 24.1f, 32.8f, 40.5f, 23.4f)
                lineToRelative(5f, -2.9f)
                curveToRelative(11.6f, -6.7f, 26.5f, -2.6f, 33f, 9.1f)
                lineToRelative(22.4f, 40.2f)
                curveToRelative(6.2f, 11.2f, 2.6f, 25.2f, -8.2f, 32f)
                lineToRelative(-4.7f, 2.9f)
                curveToRelative(-16.2f, 10.1f, -16.2f, 39.9f, 0f, 50.1f)
                lineToRelative(4.6f, 2.9f)
                curveToRelative(10.8f, 6.8f, 14.5f, 20.8f, 8.3f, 32f)
                lineTo(607f, 483.8f)
                curveToRelative(-6.5f, 11.7f, -21.4f, 15.9f, -33f, 9.1f)
                lineToRelative(-4.9f, -2.9f)
                curveToRelative(-16.4f, -9.5f, -40.5f, 4.5f, -40.5f, 23.4f)
                lineToRelative(0f, 6.1f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -5.9f)
                curveToRelative(0f, -19f, -24.2f, -33f, -40.7f, -23.5f)
                lineToRelative(-4.8f, 2.8f)
                curveToRelative(-11.6f, 6.7f, -26.4f, 2.6f, -33f, -9.1f)
                lineToRelative(-22.6f, -40.4f)
                curveToRelative(-6.2f, -11.2f, -2.6f, -25.3f, 8.3f, -32.1f)
                lineToRelative(4.4f, -2.7f)
                curveToRelative(16.3f, -10.1f, 16.3f, -40.1f, 0f, -50.2f)
                lineToRelative(-4.5f, -2.8f)
                curveToRelative(-10.9f, -6.8f, -14.5f, -20.9f, -8.3f, -32.1f)
                lineToRelative(22.5f, -40.3f)
                curveToRelative(6.5f, -11.7f, 21.4f, -15.8f, 32.9f, -9.1f)
                lineToRelative(4.8f, 2.8f)
                curveToRelative(16.5f, 9.5f, 40.7f, -4.5f, 40.7f, -23.5f)
                lineToRelative(0f, -5.9f)
                close()
                moveToRelative(99.9f, 136.2f)
                arcToRelative(52f, 52f, 0f, true, false, -104f, 0f)
                arcToRelative(52f, 52f, 0f, true, false, 104f, 0f)
                close()
            }
        }.build()
        return _UserGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserGear: ImageVector? = null

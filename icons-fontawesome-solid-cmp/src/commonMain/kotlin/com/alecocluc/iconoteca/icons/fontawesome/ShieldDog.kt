package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShieldDog: ImageVector
    get() {
        if (_ShieldDog != null) {
            return _ShieldDog!!
        }
        _ShieldDog = ImageVector.Builder(
            name = "ShieldDog",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(269.4f, 2.9f)
                curveTo(265.2f, 1f, 260.7f, 0f, 256f, 0f)
                reflectiveCurveToRelative(-9.2f, 1f, -13.4f, 2.9f)
                lineTo(54.3f, 82.8f)
                curveToRelative(-22f, 9.3f, -38.4f, 31f, -38.3f, 57.2f)
                curveToRelative(0.5f, 99.2f, 41.3f, 280.7f, 213.6f, 363.2f)
                curveToRelative(16.7f, 8f, 36.1f, 8f, 52.8f, 0f)
                curveToRelative(172.4f, -82.5f, 213.2f, -264f, 213.6f, -363.2f)
                curveToRelative(0.1f, -26.2f, -16.3f, -47.9f, -38.3f, -57.2f)
                lineTo(269.4f, 2.9f)
                close()
                moveTo(160.9f, 286.2f)
                curveToRelative(4.8f, 1.2f, 9.9f, 1.8f, 15.1f, 1.8f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -64f)
                lineToRelative(44.2f, 0f)
                curveToRelative(12.1f, 0f, 23.2f, 6.8f, 28.6f, 17.7f)
                lineToRelative(7.2f, 14.3f)
                lineToRelative(64f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 50.7f)
                curveToRelative(0f, 7.3f, -5.9f, 13.3f, -13.3f, 13.3f)
                curveToRelative(-1.8f, 0f, -3.6f, -0.4f, -5.2f, -1.1f)
                lineToRelative(-98.7f, -42.3f)
                curveToRelative(-6.6f, -2.8f, -10.8f, -9.3f, -10.8f, -16.4f)
                curveToRelative(0f, -2.8f, 0.6f, -5.5f, 1.9f, -8f)
                lineToRelative(15f, -30f)
                close()
                moveTo(160f, 160f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveToRelative(128f, 48f)
                arcToRelative(16f, 16f, 0f, true, false, -32f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, 32f, 0f)
                close()
            }
        }.build()
        return _ShieldDog!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldDog: ImageVector? = null

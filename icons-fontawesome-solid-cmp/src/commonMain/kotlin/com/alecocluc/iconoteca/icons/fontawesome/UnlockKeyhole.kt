package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UnlockKeyhole: ImageVector
    get() {
        if (_UnlockKeyhole != null) {
            return _UnlockKeyhole!!
        }
        _UnlockKeyhole = ImageVector.Builder(
            name = "UnlockKeyhole",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 32f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 224f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -70.7f, 57.3f, -128f, 128f, -128f)
                curveToRelative(63.5f, 0f, 116.1f, 46.1f, 126.2f, 106.7f)
                curveToRelative(2.9f, 17.4f, -8.8f, 33.9f, -26.3f, 36.9f)
                reflectiveCurveToRelative(-33.9f, -8.8f, -36.9f, -26.3f)
                curveTo(250f, 55.1f, 223.7f, 32f, 192f, 32f)
                close()
                moveToRelative(40f, 328f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                close()
            }
        }.build()
        return _UnlockKeyhole!!
    }

@Suppress("ObjectPropertyName")
private var _UnlockKeyhole: ImageVector? = null

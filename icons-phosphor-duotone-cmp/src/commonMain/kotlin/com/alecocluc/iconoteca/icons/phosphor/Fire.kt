package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Fire: ImageVector
    get() {
        if (_Fire != null) {
            return _Fire!!
        }
        _Fire = ImageVector.Builder(
            name = "Fire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 144f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                curveToRelative(0f, -30.57f, 14.42f, -58.26f, 31f, -80f)
                lineToRelative(33f, 32f)
                lineToRelative(26.27f, -72f)
                curveTo(159.86f, 41.92f, 208f, 88.15f, 208f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(183.89f, 153.34f)
                arcToRelative(57.6f, 57.6f, 0f, false, true, -46.56f, 46.55f)
                arcTo(8.75f, 8.75f, 0f, false, true, 136f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -1.32f, -15.89f)
                curveToRelative(16.57f, -2.79f, 30.63f, -16.85f, 33.44f, -33.45f)
                arcToRelative(8f, 8f, 0f, false, true, 15.78f, 2.68f)
                close()
                moveTo(216f, 144f)
                arcToRelative(88f, 88f, 0f, false, true, -176f, 0f)
                curveToRelative(0f, -27.92f, 11f, -56.47f, 32.66f, -84.85f)
                arcToRelative(8f, 8f, 0f, false, true, 11.93f, -0.89f)
                lineToRelative(24.12f, 23.41f)
                lineToRelative(22f, -60.41f)
                arcToRelative(8f, 8f, 0f, false, true, 12.63f, -3.41f)
                curveTo(165.21f, 36f, 216f, 84.55f, 216f, 144f)
                close()
                moveToRelative(-16f, 0f)
                curveToRelative(0f, -46.09f, -35.79f, -85.92f, -58.21f, -106.33f)
                lineTo(119.52f, 98.74f)
                arcToRelative(8f, 8f, 0f, false, true, -13.09f, 3f)
                lineTo(80.06f, 76.16f)
                curveTo(64.09f, 99.21f, 56f, 122f, 56f, 144f)
                arcToRelative(72f, 72f, 0f, false, false, 144f, 0f)
                close()
            }
        }.build()
        return _Fire!!
    }

@Suppress("ObjectPropertyName")
private var _Fire: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Ear: ImageVector
    get() {
        if (_Ear != null) {
            return _Ear!!
        }
        _Ear = ImageVector.Builder(
            name = "Ear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 104f)
                curveToRelative(0f, 40f, -14.44f, 72f, -48f, 112f)
                curveToRelative(-8.07f, 9.77f, -18.34f, 16f, -32f, 16f)
                arcToRelative(44f, 44f, 0f, false, true, -44f, -44f)
                curveToRelative(0f, -41.49f, -36f, -28f, -36f, -84f)
                arcToRelative(80f, 80f, 0f, false, true, 160f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(72f, 72f, 0f, false, false, -144f, 0f)
                curveToRelative(0f, 26.7f, 8.53f, 34.92f, 17.57f, 43.64f)
                curveTo(82.21f, 156f, 92f, 165.41f, 92f, 188f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                curveToRelative(10.24f, 0f, 18.45f, -4.16f, 25.83f, -13.09f)
                arcToRelative(8f, 8f, 0f, true, true, 12.34f, 10.18f)
                curveTo(155.81f, 233.64f, 143f, 240f, 128f, 240f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, -52f)
                curveToRelative(0f, -15.79f, -5.68f, -21.27f, -13.54f, -28.84f)
                curveTo(52.46f, 149.5f, 40f, 137.5f, 40f, 104f)
                arcToRelative(88f, 88f, 0f, false, true, 176f, 0f)
                close()
                moveToRelative(-38.13f, 57.08f)
                arcTo(8f, 8f, 0f, false, false, 166.93f, 164f)
                arcTo(8f, 8f, 0f, false, true, 152f, 160f)
                curveToRelative(0f, -9.33f, 4.82f, -15.76f, 10.4f, -23.2f)
                curveToRelative(6.37f, -8.5f, 13.6f, -18.13f, 13.6f, -32.8f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                curveToRelative(0f, 9.33f, -4.82f, 15.76f, -10.4f, 23.2f)
                curveToRelative(-6.37f, 8.5f, -13.6f, 18.13f, -13.6f, 32.8f)
                arcToRelative(24f, 24f, 0f, false, false, 44.78f, 12f)
                arcTo(8f, 8f, 0f, false, false, 177.87f, 161.08f)
                close()
            }
        }.build()
        return _Ear!!
    }

@Suppress("ObjectPropertyName")
private var _Ear: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Alien: ImageVector
    get() {
        if (_Alien != null) {
            return _Alien!!
        }
        _Alien = ImageVector.Builder(
            name = "Alien",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 24f)
                arcToRelative(88f, 88f, 0f, false, false, -88f, 88f)
                curveToRelative(0f, 48.6f, 56f, 120f, 88f, 120f)
                reflectiveCurveToRelative(88f, -71.4f, 88f, -120f)
                arcTo(88f, 88f, 0f, false, false, 128f, 24f)
                close()
                moveTo(104f, 144f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 104f, 144f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcTo(32f, 32f, 0f, false, true, 152f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 16f)
                arcToRelative(96.11f, 96.11f, 0f, false, false, -96f, 96f)
                curveToRelative(0f, 24f, 12.56f, 55.06f, 33.61f, 83f)
                curveToRelative(21.18f, 28.15f, 44.5f, 45f, 62.39f, 45f)
                reflectiveCurveToRelative(41.21f, -16.81f, 62.39f, -45f)
                curveToRelative(21.05f, -28f, 33.61f, -59f, 33.61f, -83f)
                arcTo(96.11f, 96.11f, 0f, false, false, 128f, 16f)
                close()
                moveToRelative(49.61f, 169.42f)
                curveTo(160.24f, 208.49f, 140.31f, 224f, 128f, 224f)
                reflectiveCurveToRelative(-32.24f, -15.51f, -49.61f, -38.58f)
                curveTo(59.65f, 160.5f, 48f, 132.37f, 48f, 112f)
                arcToRelative(80f, 80f, 0f, false, true, 160f, 0f)
                curveTo(208f, 132.37f, 196.35f, 160.5f, 177.61f, 185.42f)
                close()
                moveTo(120f, 136f)
                arcTo(40f, 40f, 0f, false, false, 80f, 96f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcTo(16f, 16f, 0f, false, false, 120f, 136f)
                close()
                moveTo(80f, 112f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                horizontalLineToRelative(0f)
                arcTo(24f, 24f, 0f, false, true, 80f, 112f)
                close()
                moveToRelative(96f, -16f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, 40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                arcTo(16f, 16f, 0f, false, false, 176f, 96f)
                close()
                moveToRelative(-24f, 40f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 136f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 152f, 184f)
                close()
            }
        }.build()
        return _Alien!!
    }

@Suppress("ObjectPropertyName")
private var _Alien: ImageVector? = null

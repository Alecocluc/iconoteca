package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Spade: ImageVector
    get() {
        if (_Spade != null) {
            return _Spade!!
        }
        _Spade = ImageVector.Builder(
            name = "Spade",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 136f)
                arcToRelative(48f, 48f, 0f, false, true, -79.55f, 36.18f)
                lineTo(160f, 224f)
                horizontalLineTo(96f)
                lineToRelative(15.55f, -51.82f)
                arcTo(48f, 48f, 0f, false, true, 32f, 136f)
                curveToRelative(0f, -64f, 96f, -112f, 96f, -112f)
                reflectiveCurveTo(224f, 72f, 224f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(131.58f, 16.85f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                curveTo(120.32f, 18.9f, 24f, 67.84f, 24f, 136f)
                arcToRelative(56f, 56f, 0f, false, false, 74.15f, 53f)
                lineTo(88.34f, 221.7f)
                arcTo(8f, 8f, 0f, false, false, 96f, 232f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 7.66f, -10.3f)
                lineTo(157.85f, 189f)
                arcTo(56f, 56f, 0f, false, false, 232f, 136f)
                curveTo(232f, 67.84f, 135.68f, 18.9f, 131.58f, 16.85f)
                close()
                moveTo(176f, 176f)
                arcToRelative(40f, 40f, 0f, false, true, -26.29f, -9.85f)
                arcToRelative(8f, 8f, 0f, false, false, -12.92f, 8.33f)
                lineTo(149.25f, 216f)
                horizontalLineToRelative(-42.5f)
                lineToRelative(12.46f, -41.52f)
                arcToRelative(8f, 8f, 0f, false, false, -12.92f, -8.33f)
                arcTo(40f, 40f, 0f, false, true, 40f, 136f)
                curveToRelative(0f, -29.88f, 24.41f, -56.55f, 44.89f, -73.66f)
                arcTo(279.13f, 279.13f, 0f, false, true, 128f, 33.06f)
                arcToRelative(279.13f, 279.13f, 0f, false, true, 43.11f, 29.28f)
                curveTo(208.21f, 93.34f, 216f, 119.51f, 216f, 136f)
                arcTo(40f, 40f, 0f, false, true, 176f, 176f)
                close()
            }
        }.build()
        return _Spade!!
    }

@Suppress("ObjectPropertyName")
private var _Spade: ImageVector? = null

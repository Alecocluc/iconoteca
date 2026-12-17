package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BeerStein: ImageVector
    get() {
        if (_BeerStein != null) {
            return _BeerStein!!
        }
        _BeerStein = ImageVector.Builder(
            name = "BeerStein",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 72f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 104f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(104f)
                arcTo(8f, 8f, 0f, false, false, 144f, 96f)
                close()
                moveToRelative(96f, 16f)
                verticalLineToRelative(64f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(200f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(72f)
                curveToRelative(0f, -30.88f, 28.71f, -56f, 64f, -56f)
                curveToRelative(16.77f, 0f, 32.91f, 5.8f, 44.82f, 16f)
                horizontalLineTo(160f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                verticalLineTo(88f)
                horizontalLineToRelative(16f)
                arcTo(24f, 24f, 0f, false, true, 240f, 112f)
                close()
                moveTo(57f, 64f)
                horizontalLineTo(182.62f)
                arcTo(24f, 24f, 0f, false, false, 160f, 48f)
                horizontalLineTo(145.74f)
                arcToRelative(8f, 8f, 0f, false, true, -5.53f, -2.22f)
                curveTo(131.06f, 37f, 117.87f, 32f, 104f, 32f)
                curveTo(80.82f, 32f, 61.43f, 45.76f, 57f, 64f)
                close()
                moveTo(184f, 208f)
                verticalLineTo(192.17f)
                curveToRelative(0f, -0.06f, 0f, -0.11f, 0f, -0.17f)
                reflectiveCurveToRelative(0f, -0.11f, 0f, -0.17f)
                verticalLineTo(80f)
                horizontalLineTo(56f)
                verticalLineTo(208f)
                horizontalLineTo(184f)
                close()
                moveToRelative(40f, -96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(200f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
            }
        }.build()
        return _BeerStein!!
    }

@Suppress("ObjectPropertyName")
private var _BeerStein: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShieldChevron: ImageVector
    get() {
        if (_ShieldChevron != null) {
            return _ShieldChevron!!
        }
        _ShieldChevron = ImageVector.Builder(
            name = "ShieldChevron",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(202.5f, 172.15f)
                curveToRelative(-21.39f, 40.41f, -61.72f, 56f, -72f, 59.44f)
                arcToRelative(7.54f, 7.54f, 0f, false, true, -4.92f, 0f)
                curveToRelative(-10.32f, -3.43f, -50.65f, -19f, -72f, -59.44f)
                lineTo(128f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 89.61f, 75.82f, 119.34f, 91f, 124.39f)
                arcToRelative(15.53f, 15.53f, 0f, false, false, 10f, 0f)
                curveToRelative(15.2f, -5.05f, 91f, -34.78f, 91f, -124.39f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
                moveTo(128f, 224f)
                curveToRelative(-9.26f, -3.08f, -43.29f, -16.32f, -63.87f, -49.5f)
                lineTo(128f, 129.76f)
                lineToRelative(63.87f, 44.71f)
                curveTo(171.31f, 207.61f, 137.34f, 220.85f, 128f, 224f)
                close()
                moveToRelative(80f, -109.18f)
                curveToRelative(0f, 17.64f, -3.36f, 32.63f, -8.72f, 45.34f)
                lineToRelative(-66.69f, -46.68f)
                arcToRelative(8f, 8f, 0f, false, false, -9.18f, 0f)
                lineTo(56.72f, 160.13f)
                curveTo(51.36f, 147.42f, 48f, 132.43f, 48f, 114.79f)
                verticalLineTo(56f)
                lineToRelative(160f, 0f)
                close()
            }
        }.build()
        return _ShieldChevron!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldChevron: ImageVector? = null

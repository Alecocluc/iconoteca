package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Siren: ImageVector
    get() {
        if (_Siren != null) {
            return _Siren!!
        }
        _Siren = ImageVector.Builder(
            name = "Siren",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 129f)
                verticalLineToRelative(39f)
                horizontalLineTo(48f)
                verticalLineTo(128f)
                arcToRelative(80f, 80f, 0f, false, true, 80.61f, -80f)
                curveTo(172.72f, 48.33f, 208f, 84.89f, 208f, 129f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 16f)
                verticalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(80f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.34f)
                lineToRelative(8f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineToRelative(-8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 200f, 48f)
                close()
                moveTo(50.34f, 45.66f)
                arcTo(8f, 8f, 0f, false, false, 61.66f, 34.34f)
                lineToRelative(-8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 42.34f, 37.66f)
                close()
                moveToRelative(87f, 26.45f)
                arcToRelative(8f, 8f, 0f, true, false, -2.64f, 15.78f)
                curveTo(153.67f, 91.08f, 168f, 108.32f, 168f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                curveTo(184f, 100.6f, 163.93f, 76.57f, 137.32f, 72.11f)
                close()
                moveTo(232f, 176f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                verticalLineTo(128f)
                arcToRelative(88f, 88f, 0f, false, true, 88f, -88f)
                horizontalLineToRelative(0.68f)
                curveToRelative(48.15f, 0.36f, 87.33f, 40.29f, 87.33f, 89f)
                verticalLineToRelative(31f)
                arcTo(16f, 16f, 0f, false, true, 232f, 176f)
                close()
                moveTo(56f, 160f)
                horizontalLineTo(200f)
                verticalLineTo(129f)
                curveToRelative(0f, -40f, -32.05f, -72.71f, -71.45f, -73f)
                horizontalLineTo(128f)
                arcToRelative(72f, 72f, 0f, false, false, -72f, 72f)
                close()
                moveToRelative(160f, 40f)
                verticalLineTo(176f)
                horizontalLineTo(40f)
                verticalLineToRelative(24f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Siren!!
    }

@Suppress("ObjectPropertyName")
private var _Siren: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Siren: ImageVector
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
                moveTo(232f, 176f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                verticalLineTo(128f)
                arcToRelative(88f, 88f, 0f, false, true, 88.67f, -88f)
                curveToRelative(48.15f, 0.36f, 87.33f, 40.29f, 87.33f, 89f)
                verticalLineToRelative(31f)
                arcTo(16f, 16f, 0f, false, true, 232f, 176f)
                close()
                moveTo(134.68f, 87.89f)
                curveTo(153.67f, 91.08f, 168f, 108.32f, 168f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                curveToRelative(0f, -27.4f, -20.07f, -51.43f, -46.68f, -55.89f)
                arcToRelative(8f, 8f, 0f, true, false, -2.64f, 15.78f)
                close()
                moveTo(216f, 200f)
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

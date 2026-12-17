package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Binoculars: ImageVector
    get() {
        if (_Binoculars != null) {
            return _Binoculars!!
        }
        _Binoculars = ImageVector.Builder(
            name = "Binoculars",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241f, 150.65f)
                reflectiveCurveToRelative(0f, 0f, 0f, -0.05f)
                arcToRelative(51.33f, 51.33f, 0f, false, false, -2.53f, -5.9f)
                lineTo(196.93f, 50.18f)
                arcToRelative(12f, 12f, 0f, false, false, -2.5f, -3.65f)
                arcToRelative(36f, 36f, 0f, false, false, -50.92f, 0f)
                arcTo(12f, 12f, 0f, false, false, 140f, 55f)
                verticalLineTo(76f)
                horizontalLineTo(116f)
                verticalLineTo(55f)
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.48f)
                arcToRelative(36f, 36f, 0f, false, false, -50.92f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -2.5f, 3.65f)
                lineTo(17.53f, 144.7f)
                arcTo(51.33f, 51.33f, 0f, false, false, 15f, 150.6f)
                reflectiveCurveToRelative(0f, 0f, 0f, 0.05f)
                arcTo(52f, 52f, 0f, true, false, 116f, 168f)
                verticalLineTo(100f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(68f)
                arcToRelative(52f, 52f, 0f, true, false, 101f, -17.35f)
                close()
                moveTo(80f, 62.28f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -1.22f)
                verticalLineToRelative(63.15f)
                arcToRelative(51.9f, 51.9f, 0f, false, false, -35.9f, -7.62f)
                close()
                moveTo(64f, 196f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 64f, 196f)
                close()
                moveTo(164f, 61.06f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 12f, 1.22f)
                lineToRelative(23.87f, 54.31f)
                arcToRelative(51.9f, 51.9f, 0f, false, false, -35.9f, 7.62f)
                close()
                moveTo(192f, 196f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 192f, 196f)
                close()
            }
        }.build()
        return _Binoculars!!
    }

@Suppress("ObjectPropertyName")
private var _Binoculars: ImageVector? = null

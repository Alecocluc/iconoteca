package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandPointing: ImageVector
    get() {
        if (_HandPointing != null) {
            return _HandPointing!!
        }
        _HandPointing = ImageVector.Builder(
            name = "HandPointing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 92f)
                arcToRelative(23.88f, 23.88f, 0f, false, false, -16.07f, 6.19f)
                arcTo(24f, 24f, 0f, false, false, 132f, 82.13f)
                verticalLineTo(44f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(94f)
                lineTo(72.75f, 119.94f)
                arcTo(24f, 24f, 0f, false, false, 31.2f, 144f)
                lineToRelative(4.68f, 8.25f)
                curveTo(53.21f, 182.8f, 64.66f, 203f, 77.66f, 216.33f)
                curveTo(91.28f, 230.3f, 105.86f, 236f, 128f, 236f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, -84f)
                verticalLineTo(116f)
                arcTo(24f, 24f, 0f, false, false, 188f, 92f)
                close()
                moveToRelative(16f, 60f)
                arcToRelative(76.09f, 76.09f, 0f, false, true, -76f, 76f)
                curveToRelative(-40f, 0f, -51.35f, -20.08f, -85.16f, -79.71f)
                lineTo(38.15f, 140f)
                verticalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, true, 27.71f, -16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, 0.12f)
                lineToRelative(18.68f, 30f)
                arcTo(4f, 4f, 0f, false, false, 92f, 152f)
                verticalLineTo(44f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(100f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
            }
        }.build()
        return _HandPointing!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointing: ImageVector? = null

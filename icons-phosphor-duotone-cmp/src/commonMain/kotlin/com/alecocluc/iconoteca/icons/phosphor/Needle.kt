package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Needle: ImageVector
    get() {
        if (_Needle != null) {
            return _Needle!!
        }
        _Needle = ImageVector.Builder(
            name = "Needle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(206.63f, 94.63f)
                lineToRelative(-24f, 24f)
                curveTo(128f, 128f, 40f, 216f, 40f, 216f)
                reflectiveCurveToRelative(88f, -88f, 97.37f, -142.63f)
                lineToRelative(24f, -24f)
                arcToRelative(32f, 32f, 0f, false, true, 45.26f, 45.26f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(189.66f, 66.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-16f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(16f, -16f)
                arcTo(8f, 8f, 0f, false, true, 189.66f, 66.34f)
                close()
                moveTo(224f, 72f)
                arcToRelative(39.71f, 39.71f, 0f, false, true, -11.72f, 28.28f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -4.3f, 2.23f)
                curveToRelative(-51.49f, 8.84f, -137.46f, 94.28f, -138.32f, 95.15f)
                horizontalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, -11.32f)
                horizontalLineToRelative(0f)
                curveTo(36f, 208.73f, 120.69f, 123.28f, 129.49f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 2.23f, -4.3f)
                lineToRelative(24f, -24f)
                arcTo(40f, 40f, 0f, false, true, 224f, 72f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(24f, 24f, 0f, false, false, -41f, -17f)
                lineTo(144.77f, 77.29f)
                curveToRelative(-4.41f, 21.15f, -18.9f, 46.19f, -35.49f, 69.43f)
                curveToRelative(23.24f, -16.59f, 48.28f, -31.08f, 69.43f, -35.49f)
                lineTo(201f, 89f)
                arcTo(23.85f, 23.85f, 0f, false, false, 208f, 72f)
                close()
            }
        }.build()
        return _Needle!!
    }

@Suppress("ObjectPropertyName")
private var _Needle: ImageVector? = null

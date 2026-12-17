package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Campfire: ImageVector
    get() {
        if (_Campfire != null) {
            return _Campfire!!
        }
        _Campfire = ImageVector.Builder(
            name = "Campfire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132.19f, 25.19f)
                arcToRelative(8f, 8f, 0f, false, false, -8.38f, 0f)
                arcTo(156f, 156f, 0f, false, false, 96.24f, 48f)
                curveTo(77.77f, 67.13f, 68f, 87.9f, 68f, 108f)
                arcToRelative(60f, 60f, 0f, false, false, 120f, 0f)
                curveTo(188f, 60.08f, 134.47f, 26.59f, 132.19f, 25.19f)
                close()
                moveTo(128f, 152f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                curveToRelative(0f, -24f, 24f, -40f, 24f, -40f)
                reflectiveCurveToRelative(24f, 16f, 24f, 40f)
                arcTo(24f, 24f, 0f, false, true, 128f, 152f)
                close()
                moveToRelative(95.62f, 74.42f)
                arcToRelative(8f, 8f, 0f, false, true, -10.05f, 5.2f)
                lineTo(128f, 204.39f)
                lineTo(42.43f, 231.62f)
                arcToRelative(8f, 8f, 0f, true, true, -4.85f, -15.25f)
                lineToRelative(64f, -20.37f)
                lineToRelative(-64f, -20.38f)
                arcToRelative(8f, 8f, 0f, true, true, 4.85f, -15.24f)
                lineTo(128f, 187.6f)
                lineToRelative(85.57f, -27.22f)
                arcToRelative(8f, 8f, 0f, true, true, 4.85f, 15.24f)
                lineToRelative(-64f, 20.38f)
                lineToRelative(64f, 20.37f)
                arcTo(8f, 8f, 0f, false, true, 223.62f, 226.42f)
                close()
            }
        }.build()
        return _Campfire!!
    }

@Suppress("ObjectPropertyName")
private var _Campfire: ImageVector? = null

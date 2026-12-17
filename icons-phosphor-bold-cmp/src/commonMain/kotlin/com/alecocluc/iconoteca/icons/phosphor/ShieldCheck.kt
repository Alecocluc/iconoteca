package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShieldCheck: ImageVector
    get() {
        if (_ShieldCheck != null) {
            return _ShieldCheck!!
        }
        _ShieldCheck = ImageVector.Builder(
            name = "ShieldCheck",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 56f)
                verticalLineTo(114.8f)
                curveToRelative(0f, 92.36f, 78.1f, 123f, 93.76f, 128.18f)
                arcToRelative(19.6f, 19.6f, 0f, false, false, 12.48f, 0f)
                curveTo(149.9f, 237.78f, 228f, 207.16f, 228f, 114.8f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(-4f, 78.8f)
                curveToRelative(0f, 73.56f, -60.53f, 99.53f, -76f, 105f)
                curveToRelative(-15.47f, -5.42f, -76f, -31.39f, -76f, -104.95f)
                verticalLineTo(60f)
                horizontalLineTo(204f)
                close()
                moveTo(79.51f, 144.49f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(112f, 143f)
                lineToRelative(47.51f, -47.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-56f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _ShieldCheck!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheck: ImageVector? = null

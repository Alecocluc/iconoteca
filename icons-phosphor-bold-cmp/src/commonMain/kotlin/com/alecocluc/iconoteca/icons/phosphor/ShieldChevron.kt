package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShieldChevron: ImageVector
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
                moveTo(52f, 60f)
                horizontalLineTo(204f)
                verticalLineToRelative(54.8f)
                arcToRelative(113.07f, 113.07f, 0f, false, true, -6.6f, 39.14f)
                lineToRelative(-62.52f, -43.77f)
                arcToRelative(12f, 12f, 0f, false, false, -13.76f, 0f)
                lineTo(58.6f, 153.94f)
                arcTo(113.07f, 113.07f, 0f, false, true, 52f, 114.8f)
                close()
                moveToRelative(76f, 159.75f)
                curveToRelative(-10.07f, -3.53f, -39.26f, -15.79f, -58.39f, -44.22f)
                lineTo(128f, 134.65f)
                lineToRelative(58.39f, 40.88f)
                curveTo(167.26f, 204f, 138.07f, 216.22f, 128f, 219.75f)
                close()
            }
        }.build()
        return _ShieldChevron!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldChevron: ImageVector? = null

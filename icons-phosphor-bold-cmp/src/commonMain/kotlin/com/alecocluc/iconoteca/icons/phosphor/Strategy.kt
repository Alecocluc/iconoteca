package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Strategy: ImageVector
    get() {
        if (_Strategy != null) {
            return _Strategy!!
        }
        _Strategy = ImageVector.Builder(
            name = "Strategy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 144f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 72f, 144f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 72f, 200f)
                close()
                moveTo(40f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -8.49f, -20.49f)
                lineTo(43f, 96f)
                lineTo(31.51f, 84.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(60f, 79f)
                lineTo(71.51f, 67.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(77f, 96f)
                lineToRelative(11.52f, 11.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(60f, 113f)
                lineTo(48.49f, 124.49f)
                arcTo(12f, 12f, 0f, false, true, 40f, 128f)
                close()
                moveToRelative(184.49f, 75.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(196f, 209f)
                lineToRelative(-11.51f, 11.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(179f, 192f)
                lineToRelative(-11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(196f, 175f)
                lineToRelative(11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(213f, 192f)
                close()
                moveToRelative(-43.4f, -92.62f)
                curveToRelative(-5.21f, 23f, -23.33f, 43.53f, -45.09f, 51.22f)
                arcToRelative(12f, 12f, 0f, true, true, -8f, -22.63f)
                curveToRelative(14.07f, -5f, 26.27f, -18.91f, 29.67f, -33.9f)
                curveToRelative(2.37f, -10.46f, 0.4f, -20.84f, -5.68f, -30.54f)
                verticalLineToRelative(9f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(44f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(168f)
                curveTo(180.77f, 72.61f, 185.42f, 91.76f, 181.09f, 110.89f)
                close()
            }
        }.build()
        return _Strategy!!
    }

@Suppress("ObjectPropertyName")
private var _Strategy: ImageVector? = null

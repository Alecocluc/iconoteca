package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Asterisk: ImageVector
    get() {
        if (_Asterisk != null) {
            return _Asterisk!!
        }
        _Asterisk = ImageVector.Builder(
            name = "Asterisk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.29f, 182.17f)
                arcToRelative(12f, 12f, 0f, false, true, -16.47f, 4.12f)
                lineTo(140f, 149.19f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(149.19f)
                lineToRelative(-61.82f, 37.1f)
                arcToRelative(12f, 12f, 0f, true, true, -12.35f, -20.58f)
                lineTo(104.68f, 128f)
                lineTo(41.83f, 90.29f)
                arcTo(12f, 12f, 0f, true, true, 54.18f, 69.71f)
                lineTo(116f, 106.81f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(66.81f)
                lineToRelative(61.82f, -37.1f)
                arcToRelative(12f, 12f, 0f, true, true, 12.35f, 20.58f)
                lineTo(151.32f, 128f)
                lineToRelative(62.85f, 37.71f)
                arcTo(12f, 12f, 0f, false, true, 218.29f, 182.17f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null

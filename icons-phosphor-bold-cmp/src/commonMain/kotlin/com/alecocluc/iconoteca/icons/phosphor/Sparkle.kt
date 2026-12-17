package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sparkle: ImageVector
    get() {
        if (_Sparkle != null) {
            return _Sparkle!!
        }
        _Sparkle = ImageVector.Builder(
            name = "Sparkle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199f, 125.31f)
                lineToRelative(-49.89f, -18.38f)
                lineTo(130.69f, 57f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, -37.38f, 0f)
                lineTo(74.93f, 106.93f)
                lineTo(25f, 125.31f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, 0f, 37.38f)
                lineToRelative(49.89f, 18.38f)
                lineTo(93.31f, 231f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, 37.38f, 0f)
                lineToRelative(18.38f, -49.89f)
                lineTo(199f, 162.69f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, 0f, -37.38f)
                close()
                moveToRelative(-60f, 33.9f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, -11.8f, 11.8f)
                lineTo(112f, 212.28f)
                lineTo(96.79f, 171f)
                arcTo(19.89f, 19.89f, 0f, false, false, 85f, 159.21f)
                horizontalLineToRelative(0f)
                lineTo(43.72f, 144f)
                lineTo(85f, 128.79f)
                arcTo(19.89f, 19.89f, 0f, false, false, 96.79f, 117f)
                lineTo(112f, 75.72f)
                lineTo(127.21f, 117f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 11.8f, 11.8f)
                lineTo(180.28f, 144f)
                close()
                moveTo(140f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(12f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(28f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(188f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(152f)
                arcTo(12f, 12f, 0f, false, true, 140f, 40f)
                close()
                moveTo(252f, 88f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(4f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, true, 252f, 88f)
                close()
            }
        }.build()
        return _Sparkle!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle: ImageVector? = null

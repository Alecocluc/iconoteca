package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SneakerMove: ImageVector
    get() {
        if (_SneakerMove != null) {
            return _SneakerMove!!
        }
        _SneakerMove = ImageVector.Builder(
            name = "SneakerMove",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 148f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(95.71f)
                arcToRelative(20.14f, 20.14f, 0f, false, false, -18.42f, -19.93f)
                curveTo(147.45f, 74f, 133.07f, 60f, 132.06f, 39.3f)
                arcToRelative(20f, 20f, 0f, false, false, -5.83f, -13.17f)
                lineTo(118f, 17.9f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, -27.94f, -0.34f)
                lineToRelative(-0.22f, 0.22f)
                lineToRelative(-64f, 64.11f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.28f)
                lineToRelative(0.13f, 0.13f)
                lineTo(133.25f, 214.22f)
                arcTo(19.86f, 19.86f, 0f, false, false, 147.31f, 220f)
                horizontalLineTo(236f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-8f)
                arcTo(44f, 44f, 0f, false, false, 212f, 148f)
                close()
                moveToRelative(20f, 48f)
                horizontalLineTo(148.94f)
                lineTo(45.7f, 96f)
                lineTo(103.87f, 37.7f)
                lineTo(108.18f, 42f)
                curveToRelative(2.18f, 30.66f, 24.27f, 53.22f, 55.82f, 57.3f)
                verticalLineTo(108f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                horizontalLineToRelative(16.68f)
                arcToRelative(47.8f, 47.8f, 0f, false, false, 3.7f, 12f)
                horizontalLineTo(156f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                horizontalLineToRelative(36.84f)
                arcTo(47.69f, 47.69f, 0f, false, false, 212f, 172f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
                moveTo(52f, 184f)
                horizontalLineTo(28f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(52f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(52f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(44f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                horizontalLineTo(92f)
                arcTo(12f, 12f, 0f, false, true, 104f, 208f)
                close()
            }
        }.build()
        return _SneakerMove!!
    }

@Suppress("ObjectPropertyName")
private var _SneakerMove: ImageVector? = null

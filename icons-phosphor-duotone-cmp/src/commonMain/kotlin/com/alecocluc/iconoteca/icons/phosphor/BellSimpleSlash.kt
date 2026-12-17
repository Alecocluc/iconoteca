package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BellSimpleSlash: ImageVector
    get() {
        if (_BellSimpleSlash != null) {
            return _BellSimpleSlash!!
        }
        _BellSimpleSlash = ImageVector.Builder(
            name = "BellSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 192f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -6.88f, -12f)
                curveTo(47.71f, 168.6f, 56f, 139.81f, 56f, 104f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                curveToRelative(0f, 35.82f, 8.3f, 64.6f, 14.9f, 76f)
                arcTo(8f, 8f, 0f, false, true, 208f, 192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(58.82f, 63.8f)
                arcTo(79.59f, 79.59f, 0f, false, false, 48f, 104f)
                curveToRelative(0f, 35.34f, -8.26f, 62.38f, -13.81f, 71.94f)
                arcTo(16f, 16f, 0f, false, false, 48f, 200f)
                horizontalLineTo(182.64f)
                lineToRelative(19.44f, 21.38f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(48f, 184f)
                curveToRelative(7.7f, -13.24f, 16f, -43.92f, 16f, -80f)
                arcToRelative(63.65f, 63.65f, 0f, false, true, 6.26f, -27.62f)
                lineTo(168.09f, 184f)
                close()
                moveToRelative(120f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 224f)
                close()
                moveToRelative(46f, -44.75f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, -2.93f, 0.55f)
                arcToRelative(8f, 8f, 0f, false, true, -7.44f, -5.08f)
                curveTo(196.35f, 156.19f, 192f, 129.75f, 192f, 104f)
                arcTo(64f, 64f, 0f, false, false, 96.43f, 48.31f)
                arcToRelative(8f, 8f, 0f, false, true, -7.9f, -13.91f)
                arcTo(80f, 80f, 0f, false, true, 208f, 104f)
                curveToRelative(0f, 35.35f, 8.05f, 58.59f, 10.52f, 64.88f)
                arcTo(8f, 8f, 0f, false, true, 214f, 179.25f)
                close()
            }
        }.build()
        return _BellSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleSlash: ImageVector? = null

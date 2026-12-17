package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GearFine: ImageVector
    get() {
        if (_GearFine != null) {
            return _GearFine!!
        }
        _GearFine = ImageVector.Builder(
            name = "GearFine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 128f)
                arcToRelative(80f, 80f, 0f, true, true, -80f, -80f)
                arcTo(80f, 80f, 0f, false, true, 208f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 120f)
                horizontalLineTo(215.63f)
                arcToRelative(87.27f, 87.27f, 0f, false, false, -7.74f, -28.88f)
                lineToRelative(14.18f, -8.19f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -13.86f)
                lineToRelative(-14.2f, 8.2f)
                arcToRelative(88.78f, 88.78f, 0f, false, false, -21.14f, -21.14f)
                lineToRelative(8.2f, -14.2f)
                arcToRelative(8f, 8f, 0f, false, false, -13.86f, -8f)
                lineToRelative(-8.19f, 14.18f)
                arcTo(87.27f, 87.27f, 0f, false, false, 136f, 40.37f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40.37f)
                arcToRelative(87.27f, 87.27f, 0f, false, false, -28.88f, 7.74f)
                lineTo(82.93f, 33.93f)
                arcToRelative(8f, 8f, 0f, false, false, -13.86f, 8f)
                lineToRelative(8.2f, 14.2f)
                arcTo(88.78f, 88.78f, 0f, false, false, 56.13f, 77.27f)
                lineToRelative(-14.2f, -8.2f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 13.86f)
                lineToRelative(14.18f, 8.19f)
                arcTo(87.27f, 87.27f, 0f, false, false, 40.37f, 120f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(40.37f)
                arcToRelative(87.27f, 87.27f, 0f, false, false, 7.74f, 28.88f)
                lineToRelative(-14.18f, 8.19f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, 14.93f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 4f, -1.07f)
                lineToRelative(14.2f, -8.2f)
                arcToRelative(88.78f, 88.78f, 0f, false, false, 21.14f, 21.14f)
                lineToRelative(-8.2f, 14.2f)
                arcToRelative(8f, 8f, 0f, false, false, 13.86f, 8f)
                lineToRelative(8.19f, -14.18f)
                arcTo(87.27f, 87.27f, 0f, false, false, 120f, 215.63f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(215.63f)
                arcToRelative(87.27f, 87.27f, 0f, false, false, 28.88f, -7.74f)
                lineToRelative(8.19f, 14.18f)
                arcToRelative(8f, 8f, 0f, false, false, 13.86f, -8f)
                lineToRelative(-8.2f, -14.2f)
                arcToRelative(88.78f, 88.78f, 0f, false, false, 21.14f, -21.14f)
                lineToRelative(14.2f, 8.2f)
                arcTo(8f, 8f, 0f, false, false, 225f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, -2.92f, -10.93f)
                lineToRelative(-14.18f, -8.19f)
                arcTo(87.27f, 87.27f, 0f, false, false, 215.63f, 136f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(85.31f, 185.94f)
                arcToRelative(71.92f, 71.92f, 0f, false, true, 0f, -115.88f)
                lineTo(118.76f, 128f)
                close()
                moveTo(128f, 200f)
                arcTo(71.58f, 71.58f, 0f, false, true, 99.16f, 194f)
                lineTo(132.62f, 136f)
                horizontalLineToRelative(66.92f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 200f)
                close()
                moveToRelative(4.62f, -80f)
                lineTo(99.16f, 62.05f)
                arcToRelative(71.94f, 71.94f, 0f, false, true, 100.38f, 58f)
                close()
            }
        }.build()
        return _GearFine!!
    }

@Suppress("ObjectPropertyName")
private var _GearFine: ImageVector? = null

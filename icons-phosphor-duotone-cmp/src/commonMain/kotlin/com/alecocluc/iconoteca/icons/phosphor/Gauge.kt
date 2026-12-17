package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Gauge: ImageVector
    get() {
        if (_Gauge != null) {
            return _Gauge!!
        }
        _Gauge = ImageVector.Builder(
            name = "Gauge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 160f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(161.13f)
                curveTo(24f, 103.65f, 70.15f, 56.2f, 127.63f, 56f)
                arcTo(104f, 104f, 0f, false, true, 232f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207.06f, 80.67f)
                arcTo(111.24f, 111.24f, 0f, false, false, 128f, 48f)
                horizontalLineToRelative(-0.4f)
                curveTo(66.07f, 48.21f, 16f, 99f, 16f, 161.13f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(160f)
                arcTo(111.25f, 111.25f, 0f, false, false, 207.06f, 80.67f)
                close()
                moveTo(224f, 184f)
                horizontalLineTo(119.71f)
                lineToRelative(54.76f, -75.3f)
                arcToRelative(8f, 8f, 0f, false, false, -12.94f, -9.42f)
                lineTo(99.92f, 184f)
                horizontalLineTo(32f)
                verticalLineTo(161.13f)
                curveToRelative(0f, -3.08f, 0.15f, -6.12f, 0.43f, -9.13f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(35.27f)
                curveToRelative(10.32f, -38.86f, 44f, -68.24f, 84.73f, -71.66f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64.33f)
                arcTo(96.14f, 96.14f, 0f, false, true, 221f, 136f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(23.67f)
                curveToRelative(0.21f, 2.65f, 0.33f, 5.31f, 0.33f, 8f)
                close()
            }
        }.build()
        return _Gauge!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge: ImageVector? = null

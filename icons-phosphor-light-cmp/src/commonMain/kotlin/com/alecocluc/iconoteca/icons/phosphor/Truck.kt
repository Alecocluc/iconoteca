package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Truck: ImageVector
    get() {
        if (_Truck != null) {
            return _Truck!!
        }
        _Truck = ImageVector.Builder(
            name = "Truck",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245.57f, 117.78f)
                lineToRelative(-14f, -35f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, -13f, -8.8f)
                horizontalLineTo(182f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(24f)
                arcTo(14f, 14f, 0f, false, false, 10f, 72f)
                verticalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(42.6f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineToRelative(53.2f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineTo(232f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(120f)
                arcTo(6f, 6f, 0f, false, false, 245.57f, 117.78f)
                close()
                moveTo(182f, 86f)
                horizontalLineToRelative(36.58f)
                arcToRelative(2f, 2f, 0f, false, true, 1.86f, 1.26f)
                lineTo(231.14f, 114f)
                horizontalLineTo(182f)
                close()
                moveTo(22f, 72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(170f)
                verticalLineToRelative(68f)
                horizontalLineTo(22f)
                close()
                moveTo(72f, 210f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 72f, 210f)
                close()
                moveToRelative(82.6f, -24f)
                horizontalLineTo(101.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(150f)
                horizontalLineTo(170f)
                verticalLineToRelative(15.48f)
                arcTo(30.1f, 30.1f, 0f, false, false, 154.6f, 186f)
                close()
                moveTo(184f, 210f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 184f, 210f)
                close()
                moveToRelative(50f, -26f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(213.4f)
                arcTo(30.05f, 30.05f, 0f, false, false, 184f, 162f)
                curveToRelative(-0.67f, 0f, -1.34f, 0f, -2f, 0.07f)
                verticalLineTo(126f)
                horizontalLineToRelative(52f)
                close()
            }
        }.build()
        return _Truck!!
    }

@Suppress("ObjectPropertyName")
private var _Truck: ImageVector? = null

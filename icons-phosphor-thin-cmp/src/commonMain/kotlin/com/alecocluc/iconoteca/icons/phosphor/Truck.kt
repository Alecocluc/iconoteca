package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Truck: ImageVector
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
                moveTo(243.71f, 118.52f)
                lineToRelative(-14f, -35f)
                arcTo(12f, 12f, 0f, false, false, 218.58f, 76f)
                horizontalLineTo(180f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(24f)
                arcTo(12f, 12f, 0f, false, false, 12f, 72f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(44.29f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineToRelative(56.58f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(120f)
                arcTo(4f, 4f, 0f, false, false, 243.71f, 118.52f)
                close()
                moveTo(180f, 84f)
                horizontalLineToRelative(38.58f)
                arcToRelative(4f, 4f, 0f, false, true, 3.72f, 2.51f)
                lineTo(234.09f, 116f)
                horizontalLineTo(180f)
                close()
                moveTo(20f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(172f)
                verticalLineToRelative(72f)
                horizontalLineTo(20f)
                close()
                moveTo(72f, 212f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 72f, 212f)
                close()
                moveToRelative(84.29f, -24f)
                horizontalLineTo(99.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(148f)
                horizontalLineTo(172f)
                verticalLineToRelative(18.71f)
                arcTo(28.05f, 28.05f, 0f, false, false, 156.29f, 188f)
                close()
                moveTo(184f, 212f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 184f, 212f)
                close()
                moveToRelative(52f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(211.71f)
                arcTo(28f, 28f, 0f, false, false, 180f, 164.29f)
                verticalLineTo(124f)
                horizontalLineToRelative(56f)
                close()
            }
        }.build()
        return _Truck!!
    }

@Suppress("ObjectPropertyName")
private var _Truck: ImageVector? = null

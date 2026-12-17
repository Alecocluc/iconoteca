package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Truck: ImageVector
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
                moveTo(247.43f, 117f)
                lineToRelative(-14f, -35f)
                arcTo(15.93f, 15.93f, 0f, false, false, 218.58f, 72f)
                horizontalLineTo(184f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, false, 8f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(41f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(50f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(17f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(120f)
                arcTo(8.13f, 8.13f, 0f, false, false, 247.43f, 117f)
                close()
                moveTo(72f, 208f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 72f, 208f)
                close()
                moveTo(24f, 136f)
                verticalLineTo(72f)
                horizontalLineTo(168f)
                verticalLineToRelative(64f)
                close()
                moveToRelative(160f, 72f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 184f, 208f)
                close()
                moveToRelative(0f, -96f)
                verticalLineTo(88f)
                horizontalLineToRelative(34.58f)
                lineToRelative(9.6f, 24f)
                close()
            }
        }.build()
        return _Truck!!
    }

@Suppress("ObjectPropertyName")
private var _Truck: ImageVector? = null

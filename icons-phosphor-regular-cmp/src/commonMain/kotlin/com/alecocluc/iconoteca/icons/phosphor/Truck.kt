package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Truck: ImageVector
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
                moveTo(247.42f, 117f)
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
                arcTo(7.94f, 7.94f, 0f, false, false, 247.42f, 117f)
                close()
                moveTo(184f, 88f)
                horizontalLineToRelative(34.58f)
                lineToRelative(9.6f, 24f)
                horizontalLineTo(184f)
                close()
                moveTo(24f, 72f)
                horizontalLineTo(168f)
                verticalLineToRelative(64f)
                horizontalLineTo(24f)
                close()
                moveTo(72f, 208f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 72f, 208f)
                close()
                moveToRelative(81f, -24f)
                horizontalLineTo(103f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                horizontalLineTo(24f)
                verticalLineTo(152f)
                horizontalLineTo(168f)
                verticalLineToRelative(12.31f)
                arcTo(32.11f, 32.11f, 0f, false, false, 153f, 184f)
                close()
                moveToRelative(31f, 24f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 184f, 208f)
                close()
                moveToRelative(48f, -24f)
                horizontalLineTo(215f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, -31f, -24f)
                verticalLineTo(128f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
        return _Truck!!
    }

@Suppress("ObjectPropertyName")
private var _Truck: ImageVector? = null

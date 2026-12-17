package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Thermometer: ImageVector
    get() {
        if (_Thermometer != null) {
            return _Thermometer!!
        }
        _Thermometer = ImageVector.Builder(
            name = "Thermometer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 138f)
                verticalLineTo(48f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(56f, 56f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(-32f, 70f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 120f, 208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 56f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 212f, 56f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 212f, 96f)
                close()
                moveToRelative(-84f, 57f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(65f)
                arcToRelative(32f, 32f, 0f, true, false, 16f, 0f)
                close()
                moveToRelative(-8f, 47f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 120f, 200f)
                close()
                moveToRelative(40f, -66f)
                verticalLineTo(48f)
                arcToRelative(40f, 40f, 0f, false, false, -80f, 0f)
                verticalLineToRelative(86f)
                arcToRelative(64f, 64f, 0f, true, false, 80f, 0f)
                close()
                moveToRelative(-40f, 98f)
                arcToRelative(48f, 48f, 0f, false, true, -27.42f, -87.4f)
                arcTo(8f, 8f, 0f, false, false, 96f, 138f)
                verticalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(8f, 8f, 0f, false, false, 3.42f, 6.56f)
                arcTo(48f, 48f, 0f, false, true, 120f, 232f)
                close()
            }
        }.build()
        return _Thermometer!!
    }

@Suppress("ObjectPropertyName")
private var _Thermometer: ImageVector? = null

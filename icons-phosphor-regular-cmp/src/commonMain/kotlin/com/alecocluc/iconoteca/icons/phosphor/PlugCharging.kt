package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.PlugCharging: ImageVector
    get() {
        if (_PlugCharging != null) {
            return _PlugCharging!!
        }
        _PlugCharging = ImageVector.Builder(
            name = "PlugCharging",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 56f)
                horizontalLineTo(176f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(96f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(32.55f)
                curveTo(26.28f, 56f, 24f, 60.78f, 24f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(48f)
                verticalLineToRelative(88f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(32f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineTo(72f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(168f, 184f)
                horizontalLineTo(88f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(72f)
                horizontalLineTo(192f)
                verticalLineToRelative(88f)
                arcTo(24f, 24f, 0f, false, true, 168f, 184f)
                close()
                moveToRelative(-17.42f, -60.56f)
                arcToRelative(8f, 8f, 0f, false, true, 0.91f, 7.37f)
                lineToRelative(-12f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -15f, -5.62f)
                lineToRelative(8f, -21.19f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, -7.49f, -10.81f)
                lineToRelative(12f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 15f, 5.62f)
                lineToRelative(-8f, 21.19f)
                horizontalLineTo(144f)
                arcTo(8f, 8f, 0f, false, true, 150.58f, 123.44f)
                close()
            }
        }.build()
        return _PlugCharging!!
    }

@Suppress("ObjectPropertyName")
private var _PlugCharging: ImageVector? = null

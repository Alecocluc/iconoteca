package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PlugCharging: ImageVector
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
                moveTo(224f, 58f)
                horizontalLineTo(174f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(58f)
                horizontalLineTo(94f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(58f)
                horizontalLineTo(32.55f)
                arcTo(6.1f, 6.1f, 0f, false, false, 26f, 64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(50f)
                verticalLineToRelative(90f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, 38f)
                horizontalLineToRelative(34f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineToRelative(34f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                verticalLineTo(70f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(194f, 160f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineTo(88f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, -26f)
                verticalLineTo(70f)
                horizontalLineTo(194f)
                close()
                moveToRelative(-86.93f, -28.58f)
                arcToRelative(6f, 6f, 0f, false, true, -0.69f, -5.53f)
                lineToRelative(12f, -32f)
                arcToRelative(6f, 6f, 0f, true, true, 11.24f, 4.22f)
                lineToRelative(-9f, 23.89f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 5.62f, 8.11f)
                lineToRelative(-12f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -11.24f, -4.22f)
                lineToRelative(9f, -23.89f)
                horizontalLineTo(112f)
                arcTo(6f, 6f, 0f, false, true, 107.07f, 131.42f)
                close()
            }
        }.build()
        return _PlugCharging!!
    }

@Suppress("ObjectPropertyName")
private var _PlugCharging: ImageVector? = null

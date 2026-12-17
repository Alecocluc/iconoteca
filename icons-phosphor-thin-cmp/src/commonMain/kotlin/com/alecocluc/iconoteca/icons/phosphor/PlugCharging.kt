package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PlugCharging: ImageVector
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
                moveTo(224f, 60f)
                horizontalLineTo(172f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(92f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(32.55f)
                curveTo(28.13f, 60f, 28f, 63.59f, 28f, 64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(52f)
                verticalLineToRelative(92f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(36f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(68f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(196f, 160f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(88f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(68f)
                horizontalLineTo(196f)
                close()
                moveToRelative(-87.29f, -29.72f)
                arcToRelative(4f, 4f, 0f, false, true, -0.46f, -3.68f)
                lineToRelative(12f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 7.5f, 2.8f)
                lineToRelative(-10f, 26.6f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 3.75f, 5.4f)
                lineToRelative(-12f, 32f)
                arcToRelative(4f, 4f, 0f, true, true, -7.5f, -2.8f)
                lineToRelative(10f, -26.6f)
                horizontalLineTo(112f)
                arcTo(4f, 4f, 0f, false, true, 108.71f, 130.28f)
                close()
            }
        }.build()
        return _PlugCharging!!
    }

@Suppress("ObjectPropertyName")
private var _PlugCharging: ImageVector? = null

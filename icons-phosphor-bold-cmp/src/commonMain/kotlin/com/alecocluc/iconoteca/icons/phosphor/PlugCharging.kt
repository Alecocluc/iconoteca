package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PlugCharging: ImageVector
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
                moveTo(224f, 48f)
                horizontalLineTo(180f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(100f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(32.55f)
                curveTo(24.4f, 48f, 20f, 54.18f, 20f, 60f)
                arcTo(12f, 12f, 0f, false, false, 32f, 72f)
                horizontalLineTo(44f)
                verticalLineToRelative(92f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, 44f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(208f)
                horizontalLineToRelative(28f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineTo(72f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(188f, 164f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(72f)
                horizontalLineTo(188f)
                close()
                moveToRelative(-85.86f, -29.17f)
                arcToRelative(12f, 12f, 0f, false, true, -1.38f, -11f)
                lineToRelative(12f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 22.48f, 8.42f)
                lineTo(129.32f, 116f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, true, 11.24f, 16.21f)
                lineToRelative(-12f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -22.48f, -8.42f)
                lineTo(126.68f, 140f)
                horizontalLineTo(112f)
                arcTo(12f, 12f, 0f, false, true, 102.14f, 134.83f)
                close()
            }
        }.build()
        return _PlugCharging!!
    }

@Suppress("ObjectPropertyName")
private var _PlugCharging: ImageVector? = null

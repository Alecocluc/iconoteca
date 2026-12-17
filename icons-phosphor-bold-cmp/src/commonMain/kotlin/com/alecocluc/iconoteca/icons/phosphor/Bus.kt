package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bus: ImageVector
    get() {
        if (_Bus != null) {
            return _Bus!!
        }
        _Bus = ImageVector.Builder(
            name = "Bus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 28f)
                horizontalLineTo(72f)
                arcTo(36f, 36f, 0f, false, false, 36f, 64f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(84f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(192f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(28f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(36f, 36f, 0f, false, false, 184f, 28f)
                close()
                moveTo(60f, 168f)
                verticalLineTo(112f)
                horizontalLineTo(196f)
                verticalLineToRelative(56f)
                close()
                moveTo(72f, 52f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(88f)
                horizontalLineTo(60f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 72f, 52f)
                close()
                moveToRelative(8f, 152f)
                horizontalLineTo(60f)
                verticalLineTo(192f)
                horizontalLineTo(80f)
                close()
                moveToRelative(96f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-68f, -64f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 108f, 140f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 140f)
                close()
                moveToRelative(76f, -60f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(24f, 80f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _Bus!!
    }

@Suppress("ObjectPropertyName")
private var _Bus: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Trophy: ImageVector
    get() {
        if (_Trophy != null) {
            return _Trophy!!
        }
        _Trophy = ImageVector.Builder(
            name = "Trophy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 68f)
                horizontalLineTo(204f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 56f)
                verticalLineTo(68f)
                horizontalLineTo(24f)
                arcTo(12f, 12f, 0f, false, false, 12f, 80f)
                verticalLineTo(96f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(6.66f)
                arcTo(76f, 76f, 0f, false, false, 124f, 187.89f)
                verticalLineTo(220f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(187.88f)
                curveToRelative(32.93f, -1.74f, 60.41f, -24.91f, 69.11f, -55.88f)
                horizontalLineTo(208f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 232f, 68f)
                close()
                moveTo(48f, 124f)
                arcTo(28f, 28f, 0f, false, true, 20f, 96f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(52f)
                verticalLineToRelative(36f)
                arcToRelative(77f, 77f, 0f, false, false, 1f, 12f)
                close()
                moveToRelative(148f, -12.9f)
                curveToRelative(0f, 37.71f, -30.27f, 68.62f, -67.48f, 68.9f)
                horizontalLineTo(128f)
                arcToRelative(68f, 68f, 0f, false, true, -68f, -68f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(236f, 96f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineToRelative(-5.1f)
                arcToRelative(77.35f, 77.35f, 0f, false, false, 1.1f, -12.9f)
                verticalLineTo(76f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Trophy!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy: ImageVector? = null

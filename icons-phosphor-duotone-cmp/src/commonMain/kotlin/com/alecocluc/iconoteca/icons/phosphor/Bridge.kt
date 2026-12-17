package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bridge: ImageVector
    get() {
        if (_Bridge != null) {
            return _Bridge!!
        }
        _Bridge = ImageVector.Builder(
            name = "Bridge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 168f)
                horizontalLineTo(24f)
                verticalLineTo(115.35f)
                arcTo(64f, 64f, 0f, false, false, 64f, 56f)
                arcToRelative(64f, 64f, 0f, false, false, 128f, 0f)
                arcToRelative(64f, 64f, 0f, false, false, 40f, 59.35f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 160f)
                horizontalLineTo(200f)
                verticalLineTo(101.34f)
                arcToRelative(71.89f, 71.89f, 0f, false, false, 29f, 21.42f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, -14.83f)
                arcTo(55.78f, 55.78f, 0f, false, true, 200f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcTo(56f, 56f, 0f, false, true, 72f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(55.78f, 55.78f, 0f, false, true, -35f, 51.93f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, 14.83f)
                arcToRelative(71.89f, 71.89f, 0f, false, false, 29f, -21.42f)
                verticalLineTo(160f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(184f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-88f, -33.8f)
                verticalLineTo(160f)
                horizontalLineTo(112f)
                verticalLineTo(126.2f)
                arcToRelative(72f, 72f, 0f, false, false, 32f, 0f)
                close()
                moveToRelative(-72f, -25f)
                arcToRelative(72.47f, 72.47f, 0f, false, false, 24f, 19.27f)
                verticalLineTo(160f)
                horizontalLineTo(72f)
                close()
                moveTo(160f, 160f)
                verticalLineTo(120.48f)
                arcToRelative(72.47f, 72.47f, 0f, false, false, 24f, -19.27f)
                verticalLineTo(160f)
                close()
            }
        }.build()
        return _Bridge!!
    }

@Suppress("ObjectPropertyName")
private var _Bridge: ImageVector? = null

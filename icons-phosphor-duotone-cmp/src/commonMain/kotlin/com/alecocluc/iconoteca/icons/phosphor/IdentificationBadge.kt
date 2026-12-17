package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.IdentificationBadge: ImageVector
    get() {
        if (_IdentificationBadge != null) {
            return _IdentificationBadge!!
        }
        _IdentificationBadge = ImageVector.Builder(
            name = "IdentificationBadge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 32f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 200f, 32f)
                close()
                moveTo(128f, 168f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(75.19f, 198.4f)
                arcToRelative(8f, 8f, 0f, false, false, 11.21f, -1.6f)
                arcToRelative(52f, 52f, 0f, false, true, 83.2f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, -9.6f)
                arcTo(67.88f, 67.88f, 0f, false, false, 155f, 165.51f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                arcTo(67.88f, 67.88f, 0f, false, false, 73.6f, 187.2f)
                arcTo(8f, 8f, 0f, false, false, 75.19f, 198.4f)
                close()
                moveTo(128f, 112f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 112f)
                close()
                moveToRelative(72f, -88f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveToRelative(0f, 192f)
                horizontalLineTo(56f)
                verticalLineTo(40f)
                horizontalLineTo(200f)
                close()
                moveTo(88f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88f, 64f)
                close()
            }
        }.build()
        return _IdentificationBadge!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationBadge: ImageVector? = null

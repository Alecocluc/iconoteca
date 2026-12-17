package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MopedFront: ImageVector
    get() {
        if (_MopedFront != null) {
            return _MopedFront!!
        }
        _MopedFront = ImageVector.Builder(
            name = "MopedFront",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 168f)
                verticalLineToRelative(48f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                verticalLineTo(168f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                close()
                moveTo(128f, 80f)
                arcTo(32f, 32f, 0f, true, false, 96f, 48f)
                arcTo(32f, 32f, 0f, false, false, 128f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(167.2f)
                arcToRelative(40f, 40f, 0f, false, false, -78.4f, 0f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(88.8f)
                arcToRelative(40f, 40f, 0f, false, false, 12.58f, 21.82f)
                arcTo(64.08f, 64.08f, 0f, false, false, 64f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(96f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                arcToRelative(64.08f, 64.08f, 0f, false, false, -37.38f, -58.18f)
                arcTo(40f, 40f, 0f, false, false, 167.2f, 56f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(144f, 216f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                verticalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
                moveToRelative(32f, -80f)
                verticalLineToRelative(64f)
                horizontalLineTo(160f)
                verticalLineTo(168f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(80f)
                verticalLineTo(136f)
                arcToRelative(48f, 48f, 0f, false, true, 96f, 0f)
                close()
                moveTo(104f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 104f, 48f)
                close()
            }
        }.build()
        return _MopedFront!!
    }

@Suppress("ObjectPropertyName")
private var _MopedFront: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cactus: ImageVector
    get() {
        if (_Cactus != null) {
            return _Cactus!!
        }
        _Cactus = ImageVector.Builder(
            name = "Cactus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 212f)
                horizontalLineTo(164f)
                verticalLineTo(180f)
                horizontalLineToRelative(8f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, 64f, -64f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineToRelative(-8f)
                verticalLineTo(56f)
                arcToRelative(36f, 36f, 0f, false, false, -72f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(84f)
                arcTo(16f, 16f, 0f, false, true, 68f, 76f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, 64f, 64f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(72f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(96f, 132f)
                horizontalLineTo(84f)
                arcTo(56.06f, 56.06f, 0f, false, true, 28f, 76f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(12f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, 56f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(36f)
                horizontalLineTo(100f)
                verticalLineTo(136f)
                arcTo(4f, 4f, 0f, false, false, 96f, 132f)
                close()
            }
        }.build()
        return _Cactus!!
    }

@Suppress("ObjectPropertyName")
private var _Cactus: ImageVector? = null

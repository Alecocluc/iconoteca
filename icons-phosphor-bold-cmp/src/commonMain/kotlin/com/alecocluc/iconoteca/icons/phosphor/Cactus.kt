package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cactus: ImageVector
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
                moveTo(216f, 204f)
                horizontalLineTo(172f)
                verticalLineTo(188f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 72f, -72f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                verticalLineTo(56f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineTo(84f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 72f, 72f)
                verticalLineToRelative(56f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(96f, 124f)
                horizontalLineTo(84f)
                arcTo(48.05f, 48.05f, 0f, false, true, 36f, 76f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(12f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(108f)
                verticalLineTo(136f)
                arcTo(12f, 12f, 0f, false, false, 96f, 124f)
                close()
            }
        }.build()
        return _Cactus!!
    }

@Suppress("ObjectPropertyName")
private var _Cactus: ImageVector? = null

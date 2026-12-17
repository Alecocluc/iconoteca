package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cactus: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 116f)
                horizontalLineToRelative(0f)
                arcToRelative(60f, 60f, 0f, false, true, -60f, 60f)
                horizontalLineTo(160f)
                verticalLineToRelative(40f)
                horizontalLineTo(96f)
                verticalLineTo(136f)
                horizontalLineTo(84f)
                arcTo(60f, 60f, 0f, false, true, 24f, 76f)
                horizontalLineToRelative(0f)
                arcTo(20f, 20f, 0f, false, true, 44f, 56f)
                horizontalLineToRelative(0f)
                arcTo(20f, 20f, 0f, false, true, 64f, 76f)
                arcTo(20f, 20f, 0f, false, false, 84f, 96f)
                horizontalLineTo(96f)
                verticalLineTo(56f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(0f)
                arcTo(20f, 20f, 0f, false, true, 232f, 116f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 208f)
                horizontalLineTo(168f)
                verticalLineTo(184f)
                horizontalLineToRelative(4f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, -68f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(56f)
                arcToRelative(40f, 40f, 0f, false, false, -80f, 0f)
                verticalLineTo(88f)
                horizontalLineTo(84f)
                arcTo(12f, 12f, 0f, false, true, 72f, 76f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, 68f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(64f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(96f, 128f)
                horizontalLineTo(84f)
                arcTo(52.06f, 52.06f, 0f, false, true, 32f, 76f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                horizontalLineTo(104f)
                verticalLineTo(136f)
                arcTo(8f, 8f, 0f, false, false, 96f, 128f)
                close()
            }
        }.build()
        return _Cactus!!
    }

@Suppress("ObjectPropertyName")
private var _Cactus: ImageVector? = null

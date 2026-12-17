package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Trophy: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 56f)
                verticalLineToRelative(55.1f)
                curveToRelative(0f, 39.7f, -31.75f, 72.6f, -71.45f, 72.9f)
                arcTo(72f, 72f, 0f, false, true, 56f, 112f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcTo(8f, 8f, 0f, false, true, 200f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 64f)
                horizontalLineTo(208f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 56f)
                verticalLineToRelative(8f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, false, 8f, 80f)
                verticalLineTo(96f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(3.65f)
                arcTo(80.13f, 80.13f, 0f, false, false, 120f, 191.61f)
                verticalLineTo(216f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(191.58f)
                curveToRelative(31.94f, -3.23f, 58.44f, -25.64f, 68.08f, -55.58f)
                horizontalLineTo(208f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 232f, 64f)
                close()
                moveTo(48f, 120f)
                arcTo(24f, 24f, 0f, false, true, 24f, 96f)
                verticalLineTo(80f)
                horizontalLineTo(48f)
                verticalLineToRelative(32f)
                quadToRelative(0f, 4f, 0.39f, 8f)
                close()
                moveToRelative(144f, -8.9f)
                curveToRelative(0f, 35.52f, -28.49f, 64.64f, -63.51f, 64.9f)
                horizontalLineTo(128f)
                arcToRelative(64f, 64f, 0f, false, true, -64f, -64f)
                verticalLineTo(56f)
                horizontalLineTo(192f)
                close()
                moveTo(232f, 96f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(81.81f, 81.81f, 0f, false, false, 0.5f, -8.9f)
                verticalLineTo(80f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _Trophy!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy: ImageVector? = null

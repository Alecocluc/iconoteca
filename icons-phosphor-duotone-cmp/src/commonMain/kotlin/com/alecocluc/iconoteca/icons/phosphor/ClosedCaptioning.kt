package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ClosedCaptioning: ImageVector
    get() {
        if (_ClosedCaptioning != null) {
            return _ClosedCaptioning!!
        }
        _ClosedCaptioning = ImageVector.Builder(
            name = "ClosedCaptioning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 224f, 48f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                horizontalLineTo(224f)
                verticalLineTo(192f)
                close()
                moveTo(118.93f, 151.71f)
                arcTo(8f, 8f, 0f, false, true, 116f, 162.64f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -69.28f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 13.85f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 41.58f)
                arcTo(8f, 8f, 0f, false, true, 118.93f, 151.71f)
                close()
                moveToRelative(80f, 0f)
                arcTo(8f, 8f, 0f, false, true, 196f, 162.64f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -69.28f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 13.85f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 41.58f)
                arcTo(8f, 8f, 0f, false, true, 198.93f, 151.71f)
                close()
            }
        }.build()
        return _ClosedCaptioning!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptioning: ImageVector? = null

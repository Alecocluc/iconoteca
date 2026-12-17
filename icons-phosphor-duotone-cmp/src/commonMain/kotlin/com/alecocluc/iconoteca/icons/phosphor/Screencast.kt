package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Screencast: ImageVector
    get() {
        if (_Screencast != null) {
            return _Screencast!!
        }
        _Screencast = ImageVector.Builder(
            name = "Screencast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(72f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(32f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(24f, 24f, 0f, false, false, 32f, 184f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(56.06f, 56.06f, 0f, false, false, 32f, 152f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, 72f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(88.1f, 88.1f, 0f, false, false, 32f, 120f)
                close()
            }
        }.build()
        return _Screencast!!
    }

@Suppress("ObjectPropertyName")
private var _Screencast: ImageVector? = null

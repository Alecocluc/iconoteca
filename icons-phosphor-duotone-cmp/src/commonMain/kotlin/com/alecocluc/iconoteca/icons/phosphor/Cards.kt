package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cards: ImageVector
    get() {
        if (_Cards != null) {
            return _Cards!!
        }
        _Cards = ImageVector.Builder(
            name = "Cards",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 88f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(184f)
                arcTo(8f, 8f, 0f, false, true, 192f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 72f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 88f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 184f, 72f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(184f)
                verticalLineTo(200f)
                close()
                moveTo(232f, 56f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
            }
        }.build()
        return _Cards!!
    }

@Suppress("ObjectPropertyName")
private var _Cards: ImageVector? = null

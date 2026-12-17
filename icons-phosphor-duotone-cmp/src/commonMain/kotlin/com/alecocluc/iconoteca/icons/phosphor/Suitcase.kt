package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Suitcase: ImageVector
    get() {
        if (_Suitcase != null) {
            return _Suitcase!!
        }
        _Suitcase = ImageVector.Builder(
            name = "Suitcase",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(40f, 64f)
                horizontalLineTo(88f)
                verticalLineTo(208f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, true, 40f, 64f)
                close()
                moveToRelative(176f, 0f)
                horizontalLineTo(168f)
                verticalLineTo(208f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, false, 216f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 56f)
                horizontalLineTo(176f)
                verticalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(104f)
                arcTo(24f, 24f, 0f, false, false, 80f, 48f)
                verticalLineToRelative(8f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 72f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 216f, 56f)
                close()
                moveTo(96f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(96f)
                close()
                moveToRelative(64f, 24f)
                verticalLineTo(200f)
                horizontalLineTo(96f)
                verticalLineTo(72f)
                close()
                moveTo(40f, 72f)
                horizontalLineTo(80f)
                verticalLineTo(200f)
                horizontalLineTo(40f)
                close()
                moveTo(216f, 200f)
                horizontalLineTo(176f)
                verticalLineTo(72f)
                horizontalLineToRelative(40f)
                verticalLineTo(200f)
                close()
            }
        }.build()
        return _Suitcase!!
    }

@Suppress("ObjectPropertyName")
private var _Suitcase: ImageVector? = null

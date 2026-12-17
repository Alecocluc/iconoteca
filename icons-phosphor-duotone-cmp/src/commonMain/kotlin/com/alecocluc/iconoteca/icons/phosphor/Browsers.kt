package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Browsers: ImageVector
    get() {
        if (_Browsers != null) {
            return _Browsers!!
        }
        _Browsers = ImageVector.Builder(
            name = "Browsers",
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
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(192f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 56f)
                verticalLineTo(72f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 88f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(184f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(40f, 88f)
                horizontalLineTo(184f)
                verticalLineToRelative(16f)
                horizontalLineTo(40f)
                close()
                moveTo(184f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(120f)
                horizontalLineTo(184f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(32f, -32f)
                horizontalLineTo(200f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Browsers!!
    }

@Suppress("ObjectPropertyName")
private var _Browsers: ImageVector? = null

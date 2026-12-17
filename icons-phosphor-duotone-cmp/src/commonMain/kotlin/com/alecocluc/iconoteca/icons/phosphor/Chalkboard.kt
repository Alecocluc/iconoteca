package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Chalkboard: ImageVector
    get() {
        if (_Chalkboard != null) {
            return _Chalkboard!!
        }
        _Chalkboard = ImageVector.Builder(
            name = "Chalkboard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 80f)
                verticalLineToRelative(88f)
                horizontalLineTo(120f)
                verticalLineToRelative(32f)
                horizontalLineTo(64f)
                verticalLineTo(80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 192f)
                horizontalLineToRelative(-8f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(192f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(40f, 56f)
                horizontalLineTo(216f)
                verticalLineTo(192f)
                horizontalLineTo(200f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineTo(72f)
                verticalLineTo(88f)
                horizontalLineTo(184f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                horizontalLineTo(40f)
                close()
                moveTo(184f, 192f)
                horizontalLineTo(128f)
                verticalLineTo(176f)
                horizontalLineToRelative(56f)
                close()
            }
        }.build()
        return _Chalkboard!!
    }

@Suppress("ObjectPropertyName")
private var _Chalkboard: ImageVector? = null

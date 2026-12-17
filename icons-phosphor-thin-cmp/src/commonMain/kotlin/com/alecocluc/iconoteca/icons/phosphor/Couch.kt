package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Couch: ImageVector
    get() {
        if (_Couch != null) {
            return _Couch!!
        }
        _Couch = ImageVector.Builder(
            name = "Couch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 108.7f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 72f)
                verticalLineToRelative(36.7f)
                arcTo(12f, 12f, 0f, false, false, 12f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(36f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(212f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(120f)
                arcTo(12f, 12f, 0f, false, false, 236f, 108.7f)
                close()
                moveTo(228f, 72f)
                verticalLineToRelative(36f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(68f)
                horizontalLineToRelative(92f)
                arcTo(4f, 4f, 0f, false, true, 228f, 72f)
                close()
                moveTo(32f, 68f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(72f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(28f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 32f, 68f)
                close()
                moveTo(236f, 168f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Couch!!
    }

@Suppress("ObjectPropertyName")
private var _Couch: ImageVector? = null

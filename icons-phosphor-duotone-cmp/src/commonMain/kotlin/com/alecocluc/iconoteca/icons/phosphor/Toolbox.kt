package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Toolbox: ImageVector
    get() {
        if (_Toolbox != null) {
            return _Toolbox!!
        }
        _Toolbox = ImageVector.Builder(
            name = "Toolbox",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 120f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                horizontalLineTo(176f)
                verticalLineTo(56f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(104f)
                arcTo(24f, 24f, 0f, false, false, 80f, 56f)
                verticalLineToRelative(8f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 80f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 224f, 64f)
                close()
                moveTo(96f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(96f)
                close()
                moveTo(32f, 80f)
                horizontalLineTo(224f)
                verticalLineToRelative(32f)
                horizontalLineTo(192f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(80f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(32f)
                close()
                moveTo(224f, 192f)
                horizontalLineTo(32f)
                verticalLineTo(128f)
                horizontalLineTo(64f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(64f)
                close()
            }
        }.build()
        return _Toolbox!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox: ImageVector? = null

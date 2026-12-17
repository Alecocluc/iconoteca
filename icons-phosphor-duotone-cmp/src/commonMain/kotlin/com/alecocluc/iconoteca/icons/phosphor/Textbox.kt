package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Textbox: ImageVector
    get() {
        if (_Textbox != null) {
            return _Textbox!!
        }
        _Textbox = ImageVector.Builder(
            name = "Textbox",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 240f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(64f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, false, 8f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 112f, 40f)
                close()
                moveTo(24f, 176f)
                verticalLineTo(80f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(96f)
                close()
                moveTo(248f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(88f)
                verticalLineTo(80f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(88f)
                arcTo(16f, 16f, 0f, false, true, 248f, 80f)
                close()
                moveTo(88f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(72f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(120f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 88f, 112f)
                close()
            }
        }.build()
        return _Textbox!!
    }

@Suppress("ObjectPropertyName")
private var _Textbox: ImageVector? = null

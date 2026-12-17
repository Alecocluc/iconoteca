package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Textbox: ImageVector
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
            ) {
                moveTo(112f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(68f)
                horizontalLineTo(24f)
                arcTo(12f, 12f, 0f, false, false, 12f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, false, 112f, 44f)
                close()
                moveTo(24f, 180f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(84f)
                verticalLineTo(180f)
                close()
                moveTo(244f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(88f)
                arcTo(12f, 12f, 0f, false, true, 244f, 80f)
                close()
                moveTo(84f, 112f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(68f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(116f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(80f)
                arcTo(4f, 4f, 0f, false, true, 84f, 112f)
                close()
            }
        }.build()
        return _Textbox!!
    }

@Suppress("ObjectPropertyName")
private var _Textbox: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Textbox: ImageVector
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
                moveTo(112f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(66f)
                horizontalLineTo(24f)
                arcTo(14f, 14f, 0f, false, false, 10f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(82f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(48f)
                arcTo(6f, 6f, 0f, false, false, 112f, 42f)
                close()
                moveTo(24f, 178f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(82f)
                verticalLineTo(178f)
                close()
                moveTo(246f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(88f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(88f)
                arcTo(14f, 14f, 0f, false, true, 246f, 80f)
                close()
                moveTo(86f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(70f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(118f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(80f)
                arcTo(6f, 6f, 0f, false, true, 86f, 112f)
                close()
            }
        }.build()
        return _Textbox!!
    }

@Suppress("ObjectPropertyName")
private var _Textbox: ImageVector? = null

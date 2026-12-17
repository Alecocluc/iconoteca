package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Textbox: ImageVector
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
                moveTo(112f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(60f)
                horizontalLineTo(24f)
                arcTo(20f, 20f, 0f, false, false, 4f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 112f, 36f)
                close()
                moveTo(28f, 172f)
                verticalLineTo(84f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(88f)
                close()
                moveTo(252f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(76f)
                verticalLineTo(84f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(80f)
                arcTo(20f, 20f, 0f, false, true, 252f, 80f)
                close()
                moveTo(88f, 112f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(76f)
                arcTo(12f, 12f, 0f, false, true, 88f, 112f)
                close()
            }
        }.build()
        return _Textbox!!
    }

@Suppress("ObjectPropertyName")
private var _Textbox: ImageVector? = null

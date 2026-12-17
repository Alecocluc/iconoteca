package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Paragraph: ImageVector
    get() {
        if (_Paragraph != null) {
            return _Paragraph!!
        }
        _Paragraph = ImageVector.Builder(
            name = "Paragraph",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 42f)
                horizontalLineTo(96f)
                arcToRelative(62f, 62f, 0f, false, false, 0f, 124f)
                horizontalLineToRelative(42f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(54f)
                horizontalLineToRelative(28f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(54f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(138f, 154f)
                horizontalLineTo(96f)
                arcTo(50f, 50f, 0f, false, true, 96f, 54f)
                horizontalLineToRelative(42f)
                close()
            }
        }.build()
        return _Paragraph!!
    }

@Suppress("ObjectPropertyName")
private var _Paragraph: ImageVector? = null

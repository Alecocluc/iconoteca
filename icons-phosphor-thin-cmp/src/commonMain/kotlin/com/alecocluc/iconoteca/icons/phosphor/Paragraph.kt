package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Paragraph: ImageVector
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
                moveTo(208f, 44f)
                horizontalLineTo(96f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, 120f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(52f)
                horizontalLineToRelative(32f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(52f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(140f, 156f)
                horizontalLineTo(96f)
                arcTo(52f, 52f, 0f, false, true, 96f, 52f)
                horizontalLineToRelative(44f)
                close()
            }
        }.build()
        return _Paragraph!!
    }

@Suppress("ObjectPropertyName")
private var _Paragraph: ImageVector? = null

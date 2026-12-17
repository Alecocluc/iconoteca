package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Paragraph: ImageVector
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
                moveTo(208f, 36f)
                horizontalLineTo(96f)
                arcToRelative(68f, 68f, 0f, false, false, 0f, 136f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(60f)
                horizontalLineToRelative(16f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(60f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(132f, 148f)
                horizontalLineTo(96f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, -88f)
                horizontalLineToRelative(36f)
                close()
            }
        }.build()
        return _Paragraph!!
    }

@Suppress("ObjectPropertyName")
private var _Paragraph: ImageVector? = null

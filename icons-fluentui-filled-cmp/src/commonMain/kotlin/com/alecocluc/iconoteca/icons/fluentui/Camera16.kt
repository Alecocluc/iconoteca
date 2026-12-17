package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Camera16: ImageVector
    get() {
        if (_Camera16 != null) {
            return _Camera16!!
        }
        _Camera16 = ImageVector.Builder(
            name = "Camera16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(5.28f, 2.83f)
                curveToRelative(0.25f, -0.5f, 0.77f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(2.76f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                lineTo(11.31f, 4f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(0.7f)
                lineToRelative(0.58f, -1.17f)
                close()
                moveTo(11f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                close()
            }
        }.build()
        return _Camera16!!
    }

@Suppress("ObjectPropertyName")
private var _Camera16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mail16: ImageVector
    get() {
        if (_Mail16 != null) {
            return _Mail16!!
        }
        _Mail16 = ImageVector.Builder(
            name = "Mail16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.2f)
                lineToRelative(6f, 3.23f)
                lineToRelative(6f, -3.23f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(10f, 3.34f)
                lineToRelative(-5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(2f, 6.34f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6.34f)
                close()
            }
        }.build()
        return _Mail16!!
    }

@Suppress("ObjectPropertyName")
private var _Mail16: ImageVector? = null

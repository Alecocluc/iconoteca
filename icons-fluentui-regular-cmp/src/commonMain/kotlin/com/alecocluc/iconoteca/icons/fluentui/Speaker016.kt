package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Speaker016: ImageVector
    get() {
        if (_Speaker016 != null) {
            return _Speaker016!!
        }
        _Speaker016 = ImageVector.Builder(
            name = "Speaker016",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.7f, 2.04f)
                curveToRelative(0.18f, 0.08f, 0.3f, 0.26f, 0.3f, 0.46f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.85f, 0.36f)
                lineToRelative(-2.93f, -2.88f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.48f)
                verticalLineTo(6.5f)
                curveTo(2f, 5.66f, 2.67f, 5f, 3.5f, 5f)
                horizontalLineToRelative(1.72f)
                lineToRelative(2.93f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.1f)
                close()
                moveTo(8f, 3.69f)
                lineTo(5.78f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.13f)
                lineTo(8f, 12.31f)
                verticalLineTo(3.69f)
                close()
            }
        }.build()
        return _Speaker016!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker016: ImageVector? = null

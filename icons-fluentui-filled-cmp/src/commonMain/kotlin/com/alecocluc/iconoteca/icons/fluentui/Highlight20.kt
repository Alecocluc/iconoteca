package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Highlight20: ImageVector
    get() {
        if (_Highlight20 != null) {
            return _Highlight20!!
        }
        _Highlight20 = ImageVector.Builder(
            name = "Highlight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                curveTo(3.67f, 2f, 3f, 2.67f, 3f, 3.5f)
                verticalLineToRelative(3f)
                curveTo(3f, 7.33f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(6f, 11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.07f)
                arcToRelative(2f, 2f, 0f, false, true, -1.1f, 1.8f)
                lineToRelative(-6.18f, 3.08f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 17.5f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Highlight20!!
    }

@Suppress("ObjectPropertyName")
private var _Highlight20: ImageVector? = null

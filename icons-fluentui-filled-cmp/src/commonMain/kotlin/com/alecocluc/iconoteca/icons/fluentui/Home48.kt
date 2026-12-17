package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Home48: ImageVector
    get() {
        if (_Home48 != null) {
            return _Home48!!
        }
        _Home48 = ImageVector.Builder(
            name = "Home48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.4f, 5.86f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, -4.8f, 0f)
                lineTo(8.44f, 16.6f)
                arcTo(3.91f, 3.91f, 0f, false, false, 7f, 19.63f)
                verticalLineTo(39.1f)
                arcTo(3.86f, 3.86f, 0f, false, false, 10.82f, 43f)
                horizontalLineToRelative(4.36f)
                arcTo(3.86f, 3.86f, 0f, false, false, 19f, 39.11f)
                verticalLineTo(30.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(8.61f)
                arcTo(3.86f, 3.86f, 0f, false, false, 32.83f, 43f)
                horizontalLineToRelative(4.34f)
                arcTo(3.86f, 3.86f, 0f, false, false, 41f, 39.11f)
                verticalLineTo(19.63f)
                curveToRelative(0f, -1.18f, -0.53f, -2.3f, -1.43f, -3.03f)
                lineTo(26.39f, 5.86f)
                close()
            }
        }.build()
        return _Home48!!
    }

@Suppress("ObjectPropertyName")
private var _Home48: ImageVector? = null

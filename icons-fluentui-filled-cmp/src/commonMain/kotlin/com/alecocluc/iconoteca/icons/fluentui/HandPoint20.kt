package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandPoint20: ImageVector
    get() {
        if (_HandPoint20 != null) {
            return _HandPoint20!!
        }
        _HandPoint20 = ImageVector.Builder(
            name = "HandPoint20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5.67f)
                lineToRelative(-1.31f, -0.69f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, -4.53f, 1.1f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, 0.37f, 1.32f)
                curveToRelative(4.33f, 1.87f, 5.95f, 3.58f, 6.67f, 4.9f)
                curveToRelative(0.54f, 1f, 1.61f, 1.85f, 2.9f, 1.67f)
                lineToRelative(2.87f, -0.4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.08f, -1.86f)
                lineToRelative(0.82f, -3.25f)
                arcToRelative(4f, 4f, 0f, false, false, -3.29f, -4.94f)
                lineTo(12f, 7.14f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _HandPoint20!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint20: ImageVector? = null

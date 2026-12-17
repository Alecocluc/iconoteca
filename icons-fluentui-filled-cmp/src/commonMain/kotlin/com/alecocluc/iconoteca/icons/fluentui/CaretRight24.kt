package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretRight24: ImageVector
    get() {
        if (_CaretRight24 != null) {
            return _CaretRight24!!
        }
        _CaretRight24 = ImageVector.Builder(
            name = "CaretRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 17.9f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.07f, 0.94f)
                lineToRelative(6.31f, -5.52f)
                curveToRelative(0.8f, -0.7f, 0.8f, -1.94f, 0f, -2.64f)
                lineToRelative(-6.3f, -5.52f)
                curveTo(10.25f, 4.46f, 9f, 5.03f, 9f, 6.1f)
                verticalLineToRelative(11.8f)
                close()
            }
        }.build()
        return _CaretRight24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretRight24: ImageVector? = null

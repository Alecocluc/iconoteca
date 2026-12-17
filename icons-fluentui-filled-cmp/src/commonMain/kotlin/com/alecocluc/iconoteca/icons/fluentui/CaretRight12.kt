package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretRight12: ImageVector
    get() {
        if (_CaretRight12 != null) {
            return _CaretRight12!!
        }
        _CaretRight12 = ImageVector.Builder(
            name = "CaretRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 3.28f)
                arcTo(1f, 1f, 0f, false, false, 4f, 4f)
                verticalLineToRelative(4.02f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, 0.7f)
                lineToRelative(2.04f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-2.04f, -2f)
                close()
            }
        }.build()
        return _CaretRight12!!
    }

@Suppress("ObjectPropertyName")
private var _CaretRight12: ImageVector? = null

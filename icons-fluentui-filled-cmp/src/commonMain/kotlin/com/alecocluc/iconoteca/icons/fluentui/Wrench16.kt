package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wrench16: ImageVector
    get() {
        if (_Wrench16 != null) {
            return _Wrench16!!
        }
        _Wrench16 = ImageVector.Builder(
            name = "Wrench16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                arcToRelative(4f, 4f, 0f, false, false, -3.9f, 4.91f)
                lineToRelative(-5.05f, 5.24f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 2.85f, 2.77f)
                lineToRelative(5f, -5.07f)
                arcToRelative(4f, 4f, 0f, false, false, 5.06f, -4.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.28f)
                lineTo(12f, 6.29f)
                lineTo(9.7f, 4f)
                lineToRelative(2.12f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.29f, -0.84f)
                arcTo(4.03f, 4.03f, 0f, false, false, 11f, 1f)
                close()
            }
        }.build()
        return _Wrench16!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench16: ImageVector? = null

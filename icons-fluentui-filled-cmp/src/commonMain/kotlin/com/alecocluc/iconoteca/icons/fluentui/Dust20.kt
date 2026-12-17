package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dust20: ImageVector
    get() {
        if (_Dust20 != null) {
            return _Dust20!!
        }
        _Dust20 = ImageVector.Builder(
            name = "Dust20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(2.34f, 2.65f)
                arcTo(4f, 4f, 0f, true, true, 14.65f, 10f)
                arcTo(4f, 4f, 0f, false, true, 12f, 17f)
                arcToRelative(4f, 4f, 0f, false, true, -3.9f, -3.15f)
                arcToRelative(4f, 4f, 0f, true, true, -0.01f, -7.7f)
                close()
                moveTo(5.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(19f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _Dust20!!
    }

@Suppress("ObjectPropertyName")
private var _Dust20: ImageVector? = null

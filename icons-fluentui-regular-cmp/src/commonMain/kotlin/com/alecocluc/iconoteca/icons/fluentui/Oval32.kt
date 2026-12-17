package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Oval32: ImageVector
    get() {
        if (_Oval32 != null) {
            return _Oval32!!
        }
        _Oval32 = ImageVector.Builder(
            name = "Oval32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(2f, 16f)
                arcTo(10f, 10f, 0f, false, true, 12f, 6f)
                horizontalLineToRelative(8f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 20f)
                horizontalLineToRelative(-8f)
                arcTo(10f, 10f, 0f, false, true, 2f, 16f)
                close()
            }
        }.build()
        return _Oval32!!
    }

@Suppress("ObjectPropertyName")
private var _Oval32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Oval48: ImageVector
    get() {
        if (_Oval48 != null) {
            return _Oval48!!
        }
        _Oval48 = ImageVector.Builder(
            name = "Oval48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 24f)
                arcTo(15f, 15f, 0f, false, true, 19f, 9f)
                horizontalLineToRelative(10f)
                arcToRelative(15f, 15f, 0f, true, true, 0f, 30f)
                horizontalLineTo(19f)
                arcTo(15f, 15f, 0f, false, true, 4f, 24f)
                close()
                moveToRelative(15f, -12.5f)
                arcToRelative(12.5f, 12.5f, 0f, true, false, 0f, 25f)
                horizontalLineToRelative(10f)
                arcToRelative(12.5f, 12.5f, 0f, true, false, 0f, -25f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _Oval48!!
    }

@Suppress("ObjectPropertyName")
private var _Oval48: ImageVector? = null

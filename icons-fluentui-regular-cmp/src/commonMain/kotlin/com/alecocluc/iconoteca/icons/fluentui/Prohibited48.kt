package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Prohibited48: ImageVector
    get() {
        if (_Prohibited48 != null) {
            return _Prohibited48!!
        }
        _Prohibited48 = ImageVector.Builder(
            name = "Prohibited48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.46f, 10.77f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, -24.69f, 24.69f)
                lineToRelative(24.69f, -24.69f)
                close()
                moveToRelative(1.77f, 1.77f)
                lineTo(12.54f, 37.23f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 24.69f, -24.69f)
                close()
                moveTo(9.86f, 9.86f)
                arcToRelative(20f, 20f, 0f, true, true, 28.28f, 28.28f)
                arcTo(20f, 20f, 0f, false, true, 9.86f, 9.86f)
                close()
            }
        }.build()
        return _Prohibited48!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited48: ImageVector? = null

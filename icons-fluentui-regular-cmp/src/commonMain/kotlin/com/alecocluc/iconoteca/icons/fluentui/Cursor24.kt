package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cursor24: ImageVector
    get() {
        if (_Cursor24 != null) {
            return _Cursor24!!
        }
        _Cursor24 = ImageVector.Builder(
            name = "Cursor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3.48f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.92f, 2.3f)
                lineTo(21.44f, 12.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.93f, 2.69f)
                horizontalLineToRelative(-6.85f)
                curveToRelative(-0.5f, 0f, -0.98f, 0.23f, -1.3f, 0.62f)
                lineToRelative(-4.18f, 5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.68f, -0.93f)
                verticalLineToRelative(-17f)
                close()
                moveTo(20.51f, 14f)
                lineTo(7f, 3.48f)
                verticalLineTo(20.5f)
                lineToRelative(4.2f, -5.3f)
                curveToRelative(0.59f, -0.75f, 1.5f, -1.2f, 2.46f, -1.2f)
                horizontalLineToRelative(6.85f)
                close()
            }
        }.build()
        return _Cursor24!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBounce48: ImageVector
    get() {
        if (_ArrowBounce48 != null) {
            return _ArrowBounce48!!
        }
        _ArrowBounce48 = ImageVector.Builder(
            name = "ArrowBounce48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(15f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(9.19f)
                lineTo(25f, 31.4f)
                lineToRelative(16.45f, -15.98f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.1f, 2.16f)
                lineToRelative(-17.5f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, 0f)
                lineTo(7f, 18.05f)
                verticalLineTo(29.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-15f)
                close()
            }
        }.build()
        return _ArrowBounce48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce48: ImageVector? = null

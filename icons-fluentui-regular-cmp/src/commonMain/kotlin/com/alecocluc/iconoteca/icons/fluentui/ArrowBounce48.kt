package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBounce48: ImageVector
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
                moveTo(4f, 14.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(8.3f)
                lineTo(25f, 32f)
                lineToRelative(16.87f, -16.64f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, 1.78f)
                lineToRelative(-17.75f, 17.5f)
                curveToRelative(-0.49f, 0.48f, -1.27f, 0.48f, -1.76f, 0f)
                lineTo(6.5f, 17.24f)
                verticalLineToRelative(12.58f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(14.25f)
                close()
            }
        }.build()
        return _ArrowBounce48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce48: ImageVector? = null

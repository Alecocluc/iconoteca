package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowForward32: ImageVector
    get() {
        if (_ArrowForward32 != null) {
            return _ArrowForward32!!
        }
        _ArrowForward32 = ImageVector.Builder(
            name = "ArrowForward32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.15f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(7f, 7f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-7f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(27.29f, 14f)
                horizontalLineTo(15.5f)
                arcTo(11.5f, 11.5f, 0f, false, false, 4f, 25.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveTo(3f, 18.6f, 8.6f, 13f, 15.5f, 13f)
                horizontalLineToRelative(11.8f)
                lineToRelative(-6.15f, -6.15f)
                close()
            }
        }.build()
        return _ArrowForward32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward32: ImageVector? = null

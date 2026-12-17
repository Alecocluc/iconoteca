package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowEnterLeft20: ImageVector
    get() {
        if (_ArrowEnterLeft20 != null) {
            return _ArrowEnterLeft20!!
        }
        _ArrowEnterLeft20 = ImageVector.Builder(
            name = "ArrowEnterLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.64f, 12.5f)
                lineToRelative(2.87f, 2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.02f, 1.1f)
                lineToRelative(-4.25f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.1f)
                lineToRelative(4.25f, -4f)
                arcTo(0.75f, 0.75f, 0f, true, true, 7.5f, 8.3f)
                lineTo(4.64f, 11f)
                horizontalLineToRelative(10.11f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(4.65f)
                close()
            }
        }.build()
        return _ArrowEnterLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnterLeft20: ImageVector? = null

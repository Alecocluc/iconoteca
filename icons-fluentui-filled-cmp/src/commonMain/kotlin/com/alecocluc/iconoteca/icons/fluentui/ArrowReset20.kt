package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReset20: ImageVector
    get() {
        if (_ArrowReset20 != null) {
            return _ArrowReset20!!
        }
        _ArrowReset20 = ImageVector.Builder(
            name = "ArrowReset20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.03f, 2.47f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(4.81f, 4.75f)
                horizontalLineTo(11f)
                arcTo(6.25f, 6.25f, 0f, true, true, 4.75f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcTo(4.75f, 4.75f, 0f, true, false, 11f, 6.25f)
                horizontalLineTo(4.81f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowReset20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReset20: ImageVector? = null

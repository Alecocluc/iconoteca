package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRight20: ImageVector
    get() {
        if (_ArrowRight20 != null) {
            return _ArrowRight20!!
        }
        _ArrowRight20 = ImageVector.Builder(
            name = "ArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.27f, 3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, 1.1f)
                lineToRelative(5.24f, 4.95f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(12.73f)
                lineToRelative(-5.25f, 4.96f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.04f, 1.09f)
                lineToRelative(6.41f, -6.07f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.46f)
                lineToRelative(-6.41f, -6.06f)
                close()
            }
        }.build()
        return _ArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight20: ImageVector? = null

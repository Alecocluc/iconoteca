package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRight24: ImageVector
    get() {
        if (_ArrowRight24 != null) {
            return _ArrowRight24!!
        }
        _ArrowRight24 = ImageVector.Builder(
            name = "ArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.27f, 4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, 1.1f)
                lineToRelative(6.25f, 5.95f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.73f)
                lineToRelative(-6.25f, 5.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, 1.1f)
                lineToRelative(7.42f, -7.08f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.44f)
                lineTo(13.27f, 4.2f)
                close()
            }
        }.build()
        return _ArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight24: ImageVector? = null

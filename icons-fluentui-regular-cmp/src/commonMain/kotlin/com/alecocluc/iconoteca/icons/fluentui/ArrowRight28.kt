package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRight28: ImageVector
    get() {
        if (_ArrowRight28 != null) {
            return _ArrowRight28!!
        }
        _ArrowRight28 = ImageVector.Builder(
            name = "ArrowRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.27f, 4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, 1.1f)
                lineToRelative(8.27f, 7.95f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(22.5f)
                lineToRelative(-8.27f, 7.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, 1.08f)
                lineToRelative(9.43f, -9.07f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.44f)
                lineTo(15.27f, 4.2f)
                close()
            }
        }.build()
        return _ArrowRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight28: ImageVector? = null

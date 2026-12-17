package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepInRight24: ImageVector
    get() {
        if (_ArrowStepInRight24 != null) {
            return _ArrowStepInRight24!!
        }
        _ArrowStepInRight24 = ImageVector.Builder(
            name = "ArrowStepInRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.7f, 16.23f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, 1.04f)
                lineToRelative(4.5f, -4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.04f)
                lineTo(9.8f, 6.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.1f, 1.04f)
                lineToRelative(3.3f, 3.48f)
                horizontalLineTo(2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(9.26f)
                lineToRelative(-3.3f, 3.48f)
                close()
                moveTo(22f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _ArrowStepInRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepInRight24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepInRight28: ImageVector
    get() {
        if (_ArrowStepInRight28 != null) {
            return _ArrowStepInRight28!!
        }
        _ArrowStepInRight28 = ImageVector.Builder(
            name = "ArrowStepInRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.7f, 19.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.03f, -1.06f)
                lineToRelative(4.15f, -3.96f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(11.13f)
                lineTo(9.73f, 9.29f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.04f, -1.08f)
                lineToRelative(5.5f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.08f)
                lineToRelative(-5.5f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -0.02f)
                close()
                moveTo(22f, 10f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _ArrowStepInRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepInRight28: ImageVector? = null

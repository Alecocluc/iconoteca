package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepInLeft28: ImageVector
    get() {
        if (_ArrowStepInLeft28 != null) {
            return _ArrowStepInLeft28!!
        }
        _ArrowStepInLeft28 = ImageVector.Builder(
            name = "ArrowStepInLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.3f, 19.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.03f, -1.06f)
                lineToRelative(-4.15f, -3.96f)
                horizontalLineToRelative(11.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14.12f)
                lineToRelative(4.15f, -3.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, -1.08f)
                lineToRelative(-5.5f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.08f)
                lineToRelative(5.5f, 5.25f)
                curveToRelative(0.3f, 0.29f, 0.78f, 0.28f, 1.06f, -0.02f)
                close()
                moveTo(6f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _ArrowStepInLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepInLeft28: ImageVector? = null

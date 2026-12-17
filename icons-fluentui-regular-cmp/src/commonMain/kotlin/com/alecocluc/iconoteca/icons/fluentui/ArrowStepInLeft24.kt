package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepInLeft24: ImageVector
    get() {
        if (_ArrowStepInLeft24 != null) {
            return _ArrowStepInLeft24!!
        }
        _ArrowStepInLeft24 = ImageVector.Builder(
            name = "ArrowStepInLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.3f, 16.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.1f, 1.04f)
                lineToRelative(-4.5f, -4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.04f)
                lineToRelative(4.5f, -4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.1f, 1.04f)
                lineTo(12f, 11.25f)
                horizontalLineToRelative(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.26f)
                lineToRelative(3.3f, 3.48f)
                close()
                moveTo(2f, 12f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(1.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
            }
        }.build()
        return _ArrowStepInLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepInLeft24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepOut24: ImageVector
    get() {
        if (_ArrowStepOut24 != null) {
            return _ArrowStepOut24!!
        }
        _ArrowStepOut24 = ImageVector.Builder(
            name = "ArrowStepOut24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 13.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.49f)
                lineTo(7.77f, 7.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.04f, -1.08f)
                lineToRelative(4.75f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 0f)
                lineToRelative(4.75f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 1.08f)
                lineToRelative(-3.48f, -3.3f)
                verticalLineToRelative(9.26f)
                close()
                moveTo(15f, 19f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-4.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
            }
        }.build()
        return _ArrowStepOut24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepOut24: ImageVector? = null

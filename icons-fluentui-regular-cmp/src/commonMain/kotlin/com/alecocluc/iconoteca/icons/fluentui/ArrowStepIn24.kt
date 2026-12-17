package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepIn24: ImageVector
    get() {
        if (_ArrowStepIn24 != null) {
            return _ArrowStepIn24!!
        }
        _ArrowStepIn24 = ImageVector.Builder(
            name = "ArrowStepIn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.26f)
                lineToRelative(3.48f, -3.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.04f, 1.08f)
                lineToRelative(-4.75f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 0f)
                lineTo(6.73f, 9.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -1.08f)
                lineToRelative(3.48f, 3.3f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0f, 20f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _ArrowStepIn24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepIn24: ImageVector? = null

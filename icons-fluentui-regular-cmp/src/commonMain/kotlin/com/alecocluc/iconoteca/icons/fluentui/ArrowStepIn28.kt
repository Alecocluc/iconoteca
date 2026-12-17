package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepIn28: ImageVector
    get() {
        if (_ArrowStepIn28 != null) {
            return _ArrowStepIn28!!
        }
        _ArrowStepIn28 = ImageVector.Builder(
            name = "ArrowStepIn28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11.13f)
                lineToRelative(3.96f, -4.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.08f, 1.04f)
                lineToRelative(-5.25f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, 0f)
                lineToRelative(-5.25f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.08f, -1.04f)
                lineToRelative(3.96f, 4.15f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(4f, 20f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _ArrowStepIn28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepIn28: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepOut28: ImageVector
    get() {
        if (_ArrowStepOut28 != null) {
            return _ArrowStepOut28!!
        }
        _ArrowStepOut28 = ImageVector.Builder(
            name = "ArrowStepOut28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 16.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.62f)
                lineToRelative(3.96f, 4.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.08f, -1.04f)
                lineToRelative(-5.25f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 0f)
                lineTo(8.2f, 7.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.08f, 1.04f)
                lineToRelative(3.96f, -4.15f)
                verticalLineToRelative(11.13f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
                moveToRelative(4f, 5.5f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _ArrowStepOut28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepOut28: ImageVector? = null

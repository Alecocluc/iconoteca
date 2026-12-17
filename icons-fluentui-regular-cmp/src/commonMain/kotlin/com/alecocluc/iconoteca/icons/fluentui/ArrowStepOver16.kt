package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowStepOver16: ImageVector
    get() {
        if (_ArrowStepOver16 != null) {
            return _ArrowStepOver16!!
        }
        _ArrowStepOver16 = ImageVector.Builder(
            name = "ArrowStepOver16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(12.29f, 5f)
                horizontalLineTo(9.96f)
                curveToRelative(-1.47f, 0f, -2.9f, 0f, -4.23f, 0.4f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -3.65f, 2.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.84f, 0.56f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 3.1f, -2.43f)
                curveTo(7.19f, 6f, 8.48f, 6f, 10f, 6f)
                horizontalLineToRelative(2.3f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
                moveTo(8f, 15f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _ArrowStepOver16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowStepOver16: ImageVector? = null

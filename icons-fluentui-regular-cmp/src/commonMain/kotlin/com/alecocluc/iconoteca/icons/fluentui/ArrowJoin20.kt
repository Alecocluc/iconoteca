package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowJoin20: ImageVector
    get() {
        if (_ArrowJoin20 != null) {
            return _ArrowJoin20!!
        }
        _ArrowJoin20 = ImageVector.Builder(
            name = "ArrowJoin20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(7.45f, 7.45f, 0f, false, false, 4.78f, 7f)
                arcToRelative(7.45f, 7.45f, 0f, false, false, -4.78f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -3.62f, 2.88f, -6.5f, 6.5f, -6.5f)
                horizontalLineToRelative(0.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(12.29f, 9f)
                horizontalLineToRelative(-0.79f)
                arcTo(6.46f, 6.46f, 0f, false, true, 5f, 2.5f)
                close()
                moveTo(8.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                curveToRelative(0.52f, 0f, 1f, 0.48f, 1f, 1f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.52f, -0.48f, 1f, -1f, 1f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                curveToRelative(1.08f, 0f, 2f, -0.92f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.08f, -0.92f, -2f, -2f, -2f)
                horizontalLineTo(8.5f)
                close()
            }
        }.build()
        return _ArrowJoin20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowJoin20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FastForward20: ImageVector
    get() {
        if (_FastForward20 != null) {
            return _FastForward20!!
        }
        _FastForward20 = ImageVector.Builder(
            name = "FastForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.02f, 5.49f)
                arcToRelative(1f, 1f, 0f, false, true, 1.59f, -0.81f)
                lineToRelative(5.88f, 4.31f)
                curveToRelative(0.68f, 0.5f, 0.68f, 1.52f, 0f, 2.02f)
                lineToRelative(-5.88f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.6f, -0.8f)
                verticalLineToRelative(-3.16f)
                lineToRelative(-5.4f, 3.97f)
                arcToRelative(1f, 1f, 0f, false, true, -1.6f, -0.8f)
                verticalLineTo(5.48f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -0.81f)
                lineToRelative(5.4f, 3.97f)
                verticalLineTo(5.49f)
                close()
                moveToRelative(6.88f, 4.3f)
                lineToRelative(-5.88f, -4.3f)
                verticalLineToRelative(9.02f)
                lineToRelative(5.88f, -4.3f)
                curveToRelative(0.13f, -0.1f, 0.13f, -0.31f, 0f, -0.41f)
                close()
                moveToRelative(-7f, 0f)
                lineTo(4.02f, 5.5f)
                verticalLineToRelative(9.02f)
                lineToRelative(5.88f, -4.3f)
                curveToRelative(0.13f, -0.1f, 0.13f, -0.31f, 0f, -0.41f)
                close()
            }
        }.build()
        return _FastForward20!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward20: ImageVector? = null

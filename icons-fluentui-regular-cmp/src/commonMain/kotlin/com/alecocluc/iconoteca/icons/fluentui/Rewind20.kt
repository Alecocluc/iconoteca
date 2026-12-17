package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rewind20: ImageVector
    get() {
        if (_Rewind20 != null) {
            return _Rewind20!!
        }
        _Rewind20 = ImageVector.Builder(
            name = "Rewind20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.49f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, -0.8f)
                lineToRelative(-5.87f, 4.3f)
                curveToRelative(-0.68f, 0.5f, -0.68f, 1.52f, 0f, 2.02f)
                lineToRelative(5.88f, 4.31f)
                arcToRelative(1f, 1f, 0f, false, false, 1.59f, -0.8f)
                verticalLineToRelative(-3.17f)
                lineToRelative(5.4f, 3.97f)
                arcToRelative(1f, 1f, 0f, false, false, 1.6f, -0.8f)
                verticalLineTo(5.48f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, -0.8f)
                lineTo(10f, 8.64f)
                verticalLineTo(5.49f)
                close()
                moveToRelative(-6.88f, 4.3f)
                lineTo(9f, 5.5f)
                verticalLineToRelative(9.02f)
                lineToRelative(-5.88f, -4.3f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0f, -0.41f)
                close()
                moveToRelative(7f, 0f)
                lineTo(16f, 5.5f)
                verticalLineToRelative(9.02f)
                lineToRelative(-5.88f, -4.3f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0f, -0.41f)
                close()
            }
        }.build()
        return _Rewind20!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind20: ImageVector? = null

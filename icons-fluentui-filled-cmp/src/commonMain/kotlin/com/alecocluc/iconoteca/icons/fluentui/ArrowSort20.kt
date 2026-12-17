package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSort20: ImageVector
    get() {
        if (_ArrowSort20 != null) {
            return _ArrowSort20!!
        }
        _ArrowSort20 = ImageVector.Builder(
            name = "ArrowSort20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.84f, 16.72f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.59f, 0.28f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, -0.53f, -0.22f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.07f)
                lineToRelative(1.72f, 1.73f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(10.68f)
                lineToRelative(1.72f, -1.71f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2.94f, 2.94f)
                close()
                moveTo(6.34f, 3.28f)
                arcTo(0.76f, 0.76f, 0f, false, false, 5.75f, 3f)
                curveToRelative(-0.2f, 0f, -0.38f, 0.07f, -0.53f, 0.22f)
                lineToRelative(-3f, 3f)
                arcTo(0.75f, 0.75f, 0f, false, false, 3.28f, 7.3f)
                lineTo(5f, 5.56f)
                verticalLineToRelative(10.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.57f)
                lineToRelative(1.72f, 1.71f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(6.34f, 3.28f)
                close()
            }
        }.build()
        return _ArrowSort20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSort20: ImageVector? = null

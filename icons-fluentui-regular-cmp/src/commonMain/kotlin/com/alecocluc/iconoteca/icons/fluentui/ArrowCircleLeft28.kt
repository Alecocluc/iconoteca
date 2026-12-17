package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleLeft28: ImageVector
    get() {
        if (_ArrowCircleLeft28 != null) {
            return _ArrowCircleLeft28!!
        }
        _ArrowCircleLeft28 = ImageVector.Builder(
            name = "ArrowCircleLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.78f, 19.03f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3.22f, -3.22f)
                horizontalLineToRelative(8.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.69f)
                lineToRelative(3.22f, -3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-4.5f, 4.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                close()
                moveTo(14f, 26f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(10.5f, -12f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, -21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 21f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleLeft28: ImageVector? = null

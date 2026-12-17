package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForward28: ImageVector
    get() {
        if (_ArrowForward28 != null) {
            return _ArrowForward28!!
        }
        _ArrowForward28 = ImageVector.Builder(
            name = "ArrowForward28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.97f, 6.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(5.75f, 5.75f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-5.75f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.47f, -4.47f)
                horizontalLineToRelative(-8.69f)
                arcToRelative(9.25f, 9.25f, 0f, false, false, -9.25f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                curveTo(3f, 15.81f, 7.81f, 11f, 13.75f, 11f)
                horizontalLineToRelative(8.69f)
                lineToRelative(-4.47f, -4.47f)
                close()
            }
        }.build()
        return _ArrowForward28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward28: ImageVector? = null

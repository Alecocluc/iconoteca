package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForward16: ImageVector
    get() {
        if (_ArrowForward16 != null) {
            return _ArrowForward16!!
        }
        _ArrowForward16 = ImageVector.Builder(
            name = "ArrowForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.22f, 4.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(11.44f, 8f)
                horizontalLineTo(7.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcTo(5.75f, 5.75f, 0f, false, true, 7.75f, 6.5f)
                horizontalLineToRelative(3.69f)
                lineTo(9.22f, 4.28f)
                close()
            }
        }.build()
        return _ArrowForward16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward16: ImageVector? = null

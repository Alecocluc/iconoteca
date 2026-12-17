package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineDownLeft24: ImageVector
    get() {
        if (_ArrowOutlineDownLeft24 != null) {
            return _ArrowOutlineDownLeft24!!
        }
        _ArrowOutlineDownLeft24 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.17f, 21.99f)
                arcTo(1.95f, 1.95f, 0f, false, true, 2f, 19.83f)
                lineTo(3.35f, 7.77f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, 3.32f, -1.16f)
                lineToRelative(1.27f, 1.26f)
                lineToRelative(5.3f, -5.3f)
                curveToRelative(0.76f, -0.76f, 2f, -0.76f, 2.76f, 0f)
                lineTo(21.43f, 8f)
                curveToRelative(0.76f, 0.76f, 0.76f, 2f, 0f, 2.76f)
                lineToRelative(-5.3f, 5.3f)
                lineToRelative(1.26f, 1.27f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, -1.16f, 3.32f)
                lineTo(4.17f, 21.99f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft24: ImageVector? = null

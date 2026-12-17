package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineDownLeft24: ImageVector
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
                moveTo(3.5f, 20f)
                curveToRelative(-0.03f, 0.29f, 0.21f, 0.53f, 0.5f, 0.5f)
                lineToRelative(12.06f, -1.34f)
                curveToRelative(0.38f, -0.05f, 0.54f, -0.5f, 0.27f, -0.77f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(5.84f, -5.83f)
                arcToRelative(0.45f, 0.45f, 0f, false, false, 0f, -0.64f)
                lineToRelative(-5.43f, -5.43f)
                arcToRelative(0.45f, 0.45f, 0f, false, false, -0.64f, 0f)
                lineTo(8.47f, 9.47f)
                curveToRelative(-0.3f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(0.45f, 0.45f, 0f, false, false, -0.77f, 0.27f)
                lineTo(3.5f, 20f)
                close()
                moveToRelative(0.67f, 1.99f)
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

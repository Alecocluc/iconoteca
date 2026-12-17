package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Attach16: ImageVector
    get() {
        if (_Attach16 != null) {
            return _Attach16!!
        }
        _Attach16 = ImageVector.Builder(
            name = "Attach16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.28f, 7.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.86f, 0.36f)
                lineToRelative(4.6f, -4.6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.73f, 1.77f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.71f, -0.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, -0.71f)
                lineToRelative(5.3f, -5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-5.32f, 5.29f)
                arcToRelative(2f, 2f, 0f, true, false, 2.83f, 2.83f)
                lineToRelative(5.3f, -5.3f)
                arcTo(3.49f, 3.49f, 0f, false, false, 9.5f, 2f)
                curveToRelative(-0.9f, 0f, -1.8f, 0.34f, -2.48f, 1.02f)
                lineToRelative(-4.6f, 4.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.35f)
                close()
            }
        }.build()
        return _Attach16!!
    }

@Suppress("ObjectPropertyName")
private var _Attach16: ImageVector? = null

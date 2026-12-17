package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tag16: ImageVector
    get() {
        if (_Tag16 != null) {
            return _Tag16!!
        }
        _Tag16 = ImageVector.Builder(
            name = "Tag16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-8.41f, 4.14f)
                arcToRelative(1.99f, 1.99f, 0f, false, true, 0f, -2.83f)
                lineTo(7.33f, 2.6f)
                curveToRelative(0.37f, -0.37f, 0.88f, -0.58f, 1.4f, -0.59f)
                lineTo(12f, 2f)
                arcTo(2f, 2f, 0f, false, true, 14f, 4f)
                lineToRelative(-0.02f, 3.37f)
                curveToRelative(0f, 0.53f, -0.22f, 1.03f, -0.6f, 1.4f)
                lineToRelative(-4.66f, 4.65f)
                curveToRelative(-0.78f, 0.77f, -2.05f, 0.77f, -2.84f, 0f)
                lineToRelative(-3.3f, -3.28f)
                close()
                moveToRelative(0.7f, -2.12f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(3.3f, 3.28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(4.67f, -4.65f)
                arcToRelative(1f, 1f, 0f, false, false, 0.3f, -0.7f)
                lineTo(13f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                lineTo(8.73f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.7f, 0.3f)
                lineTo(3.3f, 8.01f)
                close()
            }
        }.build()
        return _Tag16!!
    }

@Suppress("ObjectPropertyName")
private var _Tag16: ImageVector? = null

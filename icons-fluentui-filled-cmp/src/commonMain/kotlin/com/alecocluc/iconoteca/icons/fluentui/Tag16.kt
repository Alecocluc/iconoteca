package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tag16: ImageVector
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
                moveTo(2.59f, 7.31f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.3f, 3.28f)
                curveToRelative(0.78f, 0.77f, 2.05f, 0.77f, 2.83f, 0f)
                lineToRelative(4.67f, -4.65f)
                curveToRelative(0.37f, -0.37f, 0.58f, -0.87f, 0.59f, -1.4f)
                lineTo(14f, 4.01f)
                arcTo(2f, 2f, 0f, false, false, 11.99f, 2f)
                lineToRelative(-3.25f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.41f, 0.59f)
                lineTo(2.59f, 7.3f)
                close()
                moveTo(11f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _Tag16!!
    }

@Suppress("ObjectPropertyName")
private var _Tag16: ImageVector? = null

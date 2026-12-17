package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Edit32: ImageVector
    get() {
        if (_Edit32 != null) {
            return _Edit32!!
        }
        _Edit32 = ImageVector.Builder(
            name = "Edit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.12f, 5.18f)
                lineTo(4.26f, 21.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.94f, 1.74f)
                lineToRelative(-1.3f, 6.02f)
                arcToRelative(1f, 1f, 0f, false, false, 1.2f, 1.18f)
                lineToRelative(6.02f, -1.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.74f, -0.94f)
                lineTo(28.61f, 10.1f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, -6.7f, -6.71f)
                lineToRelative(-1.73f, 1.73f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, -0.06f, 0.06f)
                close()
                moveToRelative(2.5f, -1.08f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 5.29f, 5.29f)
                lineToRelative(-1.4f, 1.4f)
                lineToRelative(-5.3f, -5.29f)
                lineToRelative(1.4f, -1.4f)
                close()
                moveTo(20.5f, 6.2f)
                lineToRelative(5.3f, 5.3f)
                lineToRelative(-15.53f, 15.52f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.24f, 0.68f)
                lineTo(3f, 29f)
                lineToRelative(1.3f, -6.02f)
                curveToRelative(0.1f, -0.47f, 0.33f, -0.9f, 0.67f, -1.24f)
                lineTo(20.5f, 6.2f)
                close()
            }
        }.build()
        return _Edit32!!
    }

@Suppress("ObjectPropertyName")
private var _Edit32: ImageVector? = null

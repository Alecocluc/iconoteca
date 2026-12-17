package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Patch20: ImageVector
    get() {
        if (_Patch20 != null) {
            return _Patch20!!
        }
        _Patch20 = ImageVector.Builder(
            name = "Patch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.27f, 3.06f)
                lineToRelative(1.02f, 1.03f)
                lineToRelative(-5.2f, 5.2f)
                lineToRelative(-1.03f, -1.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.54f)
                lineToRelative(1.67f, -1.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                close()
                moveToRelative(3.46f, 13.88f)
                lineToRelative(-1.02f, -1.03f)
                lineToRelative(5.2f, -5.2f)
                lineToRelative(1.03f, 1.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 3.54f)
                lineToRelative(-1.67f, 1.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, 0f)
                close()
                moveToRelative(-8.67f, -5.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.53f)
                lineToRelative(1.67f, 1.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 0f)
                lineToRelative(8.67f, -8.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                lineToRelative(-1.67f, -1.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-8.67f, 8.67f)
                close()
                moveTo(10f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveTo(8.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(3.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveTo(10.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
            }
        }.build()
        return _Patch20!!
    }

@Suppress("ObjectPropertyName")
private var _Patch20: ImageVector? = null

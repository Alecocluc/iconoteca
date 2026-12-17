package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneLoud32: ImageVector
    get() {
        if (_MegaphoneLoud32 != null) {
            return _MegaphoneLoud32!!
        }
        _MegaphoneLoud32 = ImageVector.Builder(
            name = "MegaphoneLoud32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.72f, 5.99f)
                arcToRelative(1f, 1f, 0f, false, true, -0.68f, -1.24f)
                lineToRelative(0.83f, -2.88f)
                arcToRelative(1f, 1f, 0f, true, true, 1.92f, 0.55f)
                lineToRelative(-0.83f, 2.88f)
                arcToRelative(1f, 1f, 0f, false, true, -1.24f, 0.69f)
                close()
                moveToRelative(7.99f, -2.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.42f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
                moveToRelative(-7.12f, 19.13f)
                lineToRelative(4.75f, -2.38f)
                arcToRelative(3f, 3f, 0f, false, false, 0.78f, -4.8f)
                lineTo(16.76f, 4.88f)
                arcToRelative(3f, 3f, 0f, false, false, -4.8f, 0.78f)
                lineTo(3.32f, 22.94f)
                arcToRelative(3f, 3f, 0f, false, false, 0.56f, 3.46f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(3f, 3f, 0f, false, false, 3.46f, 0.56f)
                lineToRelative(2.72f, -1.36f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 9.81f, -4.9f)
                close()
                moveToRelative(-1.8f, 0.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -6.21f, 3.1f)
                lineToRelative(6.22f, -3.1f)
                close()
                moveTo(27f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _MegaphoneLoud32!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud32: ImageVector? = null

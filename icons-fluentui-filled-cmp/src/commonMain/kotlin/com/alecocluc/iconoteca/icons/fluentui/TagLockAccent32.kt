package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagLockAccent32: ImageVector
    get() {
        if (_TagLockAccent32 != null) {
            return _TagLockAccent32!!
        }
        _TagLockAccent32 = ImageVector.Builder(
            name = "TagLockAccent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.68f, 4f)
                arcToRelative(3f, 3f, 0f, false, false, -2.05f, 0.8f)
                lineTo(4.45f, 16.2f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -0.07f, 4.68f)
                lineToRelative(6.32f, 6.32f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.3f, 0.27f)
                verticalLineTo(22f)
                arcToRelative(4f, 4f, 0f, false, true, 3.08f, -3.9f)
                arcToRelative(5f, 5f, 0f, false, true, 8.7f, -2.38f)
                lineToRelative(0.34f, -0.34f)
                arcToRelative(3f, 3f, 0f, false, false, 0.88f, -2.12f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-6.82f)
                close()
            }
        }.build()
        return _TagLockAccent32!!
    }

@Suppress("ObjectPropertyName")
private var _TagLockAccent32: ImageVector? = null

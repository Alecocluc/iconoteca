package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoShort28: ImageVector
    get() {
        if (_VideoShort28 != null) {
            return _VideoShort28!!
        }
        _VideoShort28 = ImageVector.Builder(
            name = "VideoShort28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 24f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 22.25f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.75f, 2f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(-6.96f, 8.23f)
                curveToRelative(-1f, -0.62f, -2.29f, 0.1f, -2.29f, 1.27f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.3f, 1.27f)
                lineToRelative(4f, -2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.54f)
                lineToRelative(-4f, -2.5f)
                close()
            }
        }.build()
        return _VideoShort28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShort28: ImageVector? = null

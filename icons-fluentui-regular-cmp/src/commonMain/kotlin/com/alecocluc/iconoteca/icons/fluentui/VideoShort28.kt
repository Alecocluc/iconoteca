package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoShort28: ImageVector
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
                moveTo(7.75f, 3.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(16.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(7.75f)
                close()
                moveToRelative(3.25f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.3f, -1.27f)
                lineToRelative(4f, 2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.54f)
                lineToRelative(-4f, 2.5f)
                curveToRelative(-1f, 0.63f, -2.3f, -0.1f, -2.3f, -1.27f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _VideoShort28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShort28: ImageVector? = null

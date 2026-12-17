package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoMultiple32: ImageVector
    get() {
        if (_VideoMultiple32 != null) {
            return _VideoMultiple32!!
        }
        _VideoMultiple32 = ImageVector.Builder(
            name = "VideoMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 10f, 23f)
                horizontalLineToRelative(7.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 17.5f, 6f)
                horizontalLineTo(10f)
                close()
                moveToRelative(-6f, 4.25f)
                verticalLineToRelative(8.25f)
                arcToRelative(6.01f, 6.01f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(7.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.75f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(14f)
                curveToRelative(0f, -1.56f, 0.8f, -2.94f, 2f, -3.75f)
                close()
                moveToRelative(26f, -0.75f)
                curveToRelative(0f, -2f, -2.23f, -3.18f, -3.89f, -2.08f)
                lineTo(23.5f, 9.16f)
                verticalLineToRelative(10.68f)
                lineToRelative(2.61f, 1.74f)
                arcTo(2.5f, 2.5f, 0f, false, false, 30f, 19.5f)
                verticalLineToRelative(-10f)
                close()
            }
        }.build()
        return _VideoMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple32: ImageVector? = null

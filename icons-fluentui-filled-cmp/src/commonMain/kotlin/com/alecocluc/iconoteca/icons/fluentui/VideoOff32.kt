package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoOff32: ImageVector
    get() {
        if (_VideoOff32 != null) {
            return _VideoOff32!!
        }
        _VideoOff32 = ImageVector.Builder(
            name = "VideoOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.92f, 22.34f)
                lineToRelative(7.37f, 7.37f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineTo(4.9f, 6.3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 10.5f)
                verticalLineToRelative(11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.42f, -3.66f)
                close()
                moveToRelative(1.58f, -3.38f)
                lineToRelative(5.52f, 5.52f)
                arcTo(2.25f, 2.25f, 0f, false, false, 30f, 22.25f)
                verticalLineTo(9.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineToRelative(-3.97f, 2.74f)
                verticalLineToRelative(8.32f)
                close()
                moveTo(9.54f, 6f)
                lineTo(21f, 17.46f)
                verticalLineTo(10.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 16.5f, 6f)
                horizontalLineTo(9.54f)
                close()
            }
        }.build()
        return _VideoOff32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff32: ImageVector? = null

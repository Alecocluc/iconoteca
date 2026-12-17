package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rewind28: ImageVector
    get() {
        if (_Rewind28 != null) {
            return _Rewind28!!
        }
        _Rewind28 = ImageVector.Builder(
            name = "Rewind28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.36f, 4.86f)
                arcTo(1.63f, 1.63f, 0f, false, true, 15f, 6.13f)
                verticalLineToRelative(4.57f)
                lineToRelative(7.36f, -5.84f)
                arcTo(1.63f, 1.63f, 0f, false, true, 25f, 6.13f)
                verticalLineToRelative(15.74f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, -2.64f, 1.28f)
                lineTo(15f, 17.3f)
                verticalLineToRelative(4.56f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, -2.64f, 1.27f)
                lineTo(2.73f, 15.5f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 0f, -3f)
                lineToRelative(9.63f, -7.64f)
                close()
            }
        }.build()
        return _Rewind28!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind28: ImageVector? = null

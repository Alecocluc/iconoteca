package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rewind16: ImageVector
    get() {
        if (_Rewind16 != null) {
            return _Rewind16!!
        }
        _Rewind16 = ImageVector.Builder(
            name = "Rewind16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.46f)
                arcToRelative(1f, 1f, 0f, false, false, -1.58f, -0.81f)
                lineToRelative(-5f, 3.53f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.64f)
                lineToRelative(5f, 3.53f)
                arcTo(1f, 1f, 0f, false, false, 8f, 11.54f)
                verticalLineToRelative(-2.3f)
                lineToRelative(4.42f, 3.11f)
                arcToRelative(1f, 1f, 0f, false, false, 1.58f, -0.81f)
                verticalLineTo(4.46f)
                arcToRelative(1f, 1f, 0f, false, false, -1.58f, -0.81f)
                lineTo(8f, 6.77f)
                verticalLineToRelative(-2.3f)
                close()
                moveToRelative(0f, 3.55f)
                verticalLineToRelative(-0.02f)
                lineToRelative(5f, -3.53f)
                verticalLineToRelative(7.08f)
                lineTo(8f, 8f)
                close()
                moveToRelative(-1f, 3.53f)
                lineTo(1.99f, 8f)
                lineTo(7f, 4.46f)
                verticalLineToRelative(7.08f)
                close()
            }
        }.build()
        return _Rewind16!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind16: ImageVector? = null

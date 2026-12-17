package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tickettailor: ImageVector
    get() {
        if (_Tickettailor != null) {
            return _Tickettailor!!
        }
        _Tickettailor = ImageVector.Builder(
            name = "Tickettailor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.328f, 19.239f)
                lineTo(15.283f, 0.631f)
                arcToRelative(0.913f, 0.913f, 0f, false, false, -1.15f, -0.586f)
                lineToRelative(-3.374f, 1.096f)
                arcToRelative(2.146f, 2.146f, 0f, true, true, -4.083f, 1.325f)
                lineTo(3.131f, 3.62f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.469f, 0.92f)
                lineToRelative(6.159f, 18.955f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 0.92f, 0.469f)
                lineToRelative(3.545f, -1.152f)
                arcToRelative(2.148f, 2.148f, 0f, true, true, 4.085f, -1.327f)
                lineToRelative(3.372f, -1.096f)
                arcToRelative(0.913f, 0.913f, 0f, false, false, 0.586f, -1.15f)
                close()
                moveTo(10.302f, 14.52f)
                horizontalLineTo(8.578f)
                verticalLineTo(8.345f)
                horizontalLineTo(6.506f)
                verticalLineTo(6.673f)
                horizontalLineToRelative(5.857f)
                verticalLineToRelative(1.672f)
                horizontalLineToRelative(-2.061f)
                close()
                moveToRelative(6.865f, -3.577f)
                horizontalLineToRelative(-2.061f)
                verticalLineToRelative(6.176f)
                horizontalLineTo(13.38f)
                verticalLineToRelative(-6.176f)
                horizontalLineToRelative(-2.073f)
                verticalLineTo(9.271f)
                horizontalLineToRelative(5.86f)
                close()
            }
        }.build()
        return _Tickettailor!!
    }

@Suppress("ObjectPropertyName")
private var _Tickettailor: ImageVector? = null

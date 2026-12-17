package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Literal: ImageVector
    get() {
        if (_Literal != null) {
            return _Literal!!
        }
        _Literal = ImageVector.Builder(
            name = "Literal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.148f, 5.719f)
                lineToRelative(0.128f, -1.798f)
                lineToRelative(3.234f, 0.223f)
                lineToRelative(-1.52f, -2.902f)
                lineToRelative(1.63f, -0.836f)
                lineTo(16.176f, 3.4f)
                lineToRelative(1.966f, -2.75f)
                lineToRelative(1.495f, 1.05f)
                lineToRelative(-1.916f, 2.665f)
                lineToRelative(3.212f, 0.221f)
                lineToRelative(-0.128f, 1.797f)
                lineToRelative(-3.167f, -0.217f)
                lineToRelative(1.498f, 2.878f)
                lineToRelative(-1.628f, 0.836f)
                lineToRelative(-1.578f, -3.017f)
                lineToRelative(-1.99f, 2.771f)
                lineToRelative(-1.495f, -1.05f)
                lineTo(14.36f, 5.94f)
                close()
                moveToRelative(-8.129f, 9.513f)
                lineTo(5.197f, 0f)
                lineToRelative(2.569f, 0.355f)
                lineToRelative(-1.817f, 12.708f)
                lineToRelative(5.978f, 0.825f)
                lineToRelative(-0.361f, 2.525f)
                close()
                moveTo(20.981f, 21.7f)
                lineTo(4.328f, 24f)
                lineToRelative(-0.36f, -2.524f)
                lineToRelative(16.652f, -2.3f)
                close()
            }
        }.build()
        return _Literal!!
    }

@Suppress("ObjectPropertyName")
private var _Literal: ImageVector? = null

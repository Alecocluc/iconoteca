package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Samsclub: ImageVector
    get() {
        if (_Samsclub != null) {
            return _Samsclub!!
        }
        _Samsclub = ImageVector.Builder(
            name = "Samsclub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.275f, 1.71f)
                lineToRelative(9.403f, 9.504f)
                arcToRelative(1.119f, 1.119f, 0f, false, true, 0.001f, 1.569f)
                lineToRelative(-9.401f, 9.507f)
                lineToRelative(-1.624f, -1.64f)
                arcToRelative(1.136f, 1.136f, 0f, false, true, 0f, -1.596f)
                lineTo(19.631f, 12f)
                lineToRelative(-6.917f, -6.99f)
                arcToRelative(1.225f, 1.225f, 0f, false, true, 0f, -1.72f)
                lineToRelative(1.56f, -1.579f)
                close()
                moveToRelative(-3.026f, 1.572f)
                lineTo(9.695f, 1.71f)
                lineTo(0.34f, 11.17f)
                arcToRelative(1.186f, 1.186f, 0f, false, false, 0f, 1.663f)
                lineToRelative(9.356f, 9.457f)
                lineToRelative(1.553f, -1.57f)
                arcToRelative(1.237f, 1.237f, 0f, false, false, 0f, -1.737f)
                lineTo(4.341f, 12f)
                lineToRelative(6.909f, -6.985f)
                arcToRelative(1.235f, 1.235f, 0f, false, false, -0.001f, -1.734f)
                close()
            }
        }.build()
        return _Samsclub!!
    }

@Suppress("ObjectPropertyName")
private var _Samsclub: ImageVector? = null

package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Linksys: ImageVector
    get() {
        if (_Linksys != null) {
            return _Linksys!!
        }
        _Linksys = ImageVector.Builder(
            name = "Linksys",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.871f, 0f)
                curveToRelative(-1.7024f, 0f, -3.082f, 1.38f, -3.082f, 3.082f)
                curveToRelative(0f, 1.7025f, 1.38f, 3.08f, 3.082f, 3.082f)
                curveToRelative(1.7026f, 0f, 3.082f, -1.3795f, 3.082f, -3.082f)
                curveToRelative(0f, -1.7024f, -1.3795f, -3.082f, -3.082f, -3.082f)
                close()
                moveTo(1.047f, 0.488f)
                verticalLineTo(24f)
                horizontalLineToRelative(21.3105f)
                verticalLineToRelative(-3.469f)
                horizontalLineTo(5.166f)
                verticalLineTo(0.488f)
                close()
                moveToRelative(7.156f, 0f)
                verticalLineToRelative(17.156f)
                horizontalLineToRelative(14.154f)
                verticalLineToRelative(-3.4707f)
                horizontalLineToRelative(-10.039f)
                verticalLineTo(0.488f)
                close()
            }
        }.build()
        return _Linksys!!
    }

@Suppress("ObjectPropertyName")
private var _Linksys: ImageVector? = null

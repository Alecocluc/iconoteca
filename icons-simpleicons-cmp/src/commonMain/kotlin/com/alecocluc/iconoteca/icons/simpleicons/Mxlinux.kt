package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mxlinux: ImageVector
    get() {
        if (_Mxlinux != null) {
            return _Mxlinux!!
        }
        _Mxlinux = ImageVector.Builder(
            name = "Mxlinux",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.001f, 13.301f)
                lineToRelative(3.277f, 3.819f)
                lineToRelative(-0.75f, 0.9f)
                lineToRelative(-2.133f, -2.521f)
                lineToRelative(-1.131f, -1.338f)
                lineToRelative(0.737f, -0.86f)
                close()
                moveTo(24f, 2.41f)
                verticalLineToRelative(19.182f)
                curveToRelative(0f, 0.655f, -0.531f, 1.186f, -1.186f, 1.186f)
                horizontalLineTo(1.186f)
                arcTo(1.186f, 1.186f, 0f, false, true, 0f, 21.591f)
                verticalLineTo(2.409f)
                curveToRelative(0f, -0.655f, 0.531f, -1.186f, 1.186f, -1.186f)
                horizontalLineToRelative(21.628f)
                curveToRelative(0.655f, 0f, 1.186f, 0.53f, 1.186f, 1.186f)
                close()
                moveToRelative(-2.241f, 17.09f)
                lineToRelative(-2.116f, -2.542f)
                lineToRelative(-2.115f, -2.541f)
                lineToRelative(-0.586f, 0.704f)
                lineToRelative(-3.25f, -3.788f)
                lineToRelative(4.913f, -5.73f)
                lineToRelative(-1.175f, -1.008f)
                lineToRelative(-4.76f, 5.549f)
                lineToRelative(-4.743f, -5.527f)
                lineToRelative(-1.947f, 1.67f)
                lineToRelative(5f, 5.827f)
                lineToRelative(-0.73f, 0.851f)
                lineToRelative(-1.24f, -1.465f)
                lineToRelative(-3.384f, 4f)
                lineToRelative(-3.385f, 4f)
                horizontalLineToRelative(19.518f)
                close()
            }
        }.build()
        return _Mxlinux!!
    }

@Suppress("ObjectPropertyName")
private var _Mxlinux: ImageVector? = null

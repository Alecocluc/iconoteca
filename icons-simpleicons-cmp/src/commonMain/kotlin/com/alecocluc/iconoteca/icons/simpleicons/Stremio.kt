package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stremio: ImageVector
    get() {
        if (_Stremio != null) {
            return _Stremio!!
        }
        _Stremio = ImageVector.Builder(
            name = "Stremio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, -0.85f, 0.354f)
                lineTo(0.353f, 11.15f)
                curveToRelative(-0.47f, 0.47f, -0.47f, 1.227f, 0f, 1.697f)
                lineTo(11.15f, 23.647f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 1.7f, 0f)
                lineToRelative(10.797f, -10.8f)
                curveToRelative(0.47f, -0.47f, 0.47f, -1.226f, 0f, -1.696f)
                lineTo(12.85f, 0.354f)
                arcTo(1.2f, 1.2f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(-1.674f, 7.586f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0.002f, 0f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0.129f, 0.04f)
                lineToRelative(5.729f, 4.214f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, 0.323f)
                lineToRelative(-5.73f, 4.213f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, -0.317f, -0.16f)
                verticalLineToRelative(-8.43f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0.187f, -0.2f)
                close()
            }
        }.build()
        return _Stremio!!
    }

@Suppress("ObjectPropertyName")
private var _Stremio: ImageVector? = null

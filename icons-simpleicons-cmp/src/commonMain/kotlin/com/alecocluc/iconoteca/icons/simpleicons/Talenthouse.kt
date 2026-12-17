package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Talenthouse: ImageVector
    get() {
        if (_Talenthouse != null) {
            return _Talenthouse!!
        }
        _Talenthouse = ImageVector.Builder(
            name = "Talenthouse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.373f, 7.42f)
                verticalLineTo(0f)
                horizontalLineTo(1.627f)
                verticalLineToRelative(7.42f)
                horizontalLineToRelative(6.66f)
                verticalLineTo(24f)
                horizontalLineToRelative(7.428f)
                verticalLineTo(7.42f)
                horizontalLineToRelative(6.66f)
                close()
                moveTo(12.31f, 0f)
                horizontalLineToRelative(-0.623f)
                close()
                moveToRelative(-0.004f, 3.41f)
                verticalLineTo(0.618f)
                horizontalLineToRelative(8.865f)
                lineTo(17.652f, 3.41f)
                close()
                moveToRelative(-5.948f, 0f)
                lineTo(2.83f, 0.618f)
                horizontalLineToRelative(8.857f)
                verticalLineTo(3.41f)
                horizontalLineTo(6.358f)
                close()
                moveToRelative(-0.608f, 0.308f)
                lineToRelative(-3.503f, 2.76f)
                verticalLineTo(0.949f)
                close()
                moveTo(2.837f, 6.802f)
                lineToRelative(3.52f, -2.781f)
                horizontalLineToRelative(4.894f)
                lineTo(8.46f, 6.8f)
                horizontalLineTo(2.837f)
                close()
                moveToRelative(6.068f, 0.438f)
                lineToRelative(2.78f, -2.782f)
                verticalLineToRelative(14.781f)
                lineToRelative(-1.602f, 2.046f)
                lineToRelative(-1.183f, 1.51f)
                close()
                moveToRelative(0.326f, 16.142f)
                lineToRelative(0.555f, -0.706f)
                lineToRelative(2.216f, -2.825f)
                lineToRelative(2.77f, 3.535f)
                close()
                moveToRelative(3.078f, -18.924f)
                lineToRelative(2.786f, 2.782f)
                verticalLineToRelative(15.556f)
                lineToRelative(-2.786f, -3.556f)
                close()
                moveTo(15.55f, 6.8f)
                lineToRelative(-2.8f, -2.78f)
                horizontalLineToRelative(4.904f)
                lineToRelative(3.519f, 2.78f)
                horizontalLineToRelative(-5.623f)
                close()
                moveToRelative(6.206f, -0.322f)
                lineTo(18.25f, 3.71f)
                lineTo(21.744f, 0.963f)
                lineToRelative(0.02f, -0.015f)
                close()
            }
        }.build()
        return _Talenthouse!!
    }

@Suppress("ObjectPropertyName")
private var _Talenthouse: ImageVector? = null

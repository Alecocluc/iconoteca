package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Webpack: ImageVector
    get() {
        if (_Webpack != null) {
            return _Webpack!!
        }
        _Webpack = ImageVector.Builder(
            name = "Webpack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.1987f, 18.498f)
                lineToRelative(-9.7699f, 5.5022f)
                verticalLineToRelative(-4.2855f)
                lineToRelative(6.0872f, -3.3338f)
                lineToRelative(3.6826f, 2.117f)
                close()
                moveToRelative(0.6683f, -0.6026f)
                verticalLineTo(6.3884f)
                lineToRelative(-3.5752f, 2.0544f)
                verticalLineToRelative(7.396f)
                close()
                moveToRelative(-21.0657f, 0.6026f)
                lineToRelative(9.7699f, 5.5022f)
                verticalLineToRelative(-4.2855f)
                lineTo(5.484f, 16.3809f)
                lineToRelative(-3.6826f, 2.117f)
                close()
                moveToRelative(-0.6683f, -0.6026f)
                verticalLineTo(6.3884f)
                lineToRelative(3.5751f, 2.0544f)
                verticalLineToRelative(7.396f)
                close()
                moveToRelative(0.4183f, -12.2515f)
                lineToRelative(10.0199f, -5.644f)
                verticalLineToRelative(4.1434f)
                lineTo(5.152f, 7.6586f)
                lineToRelative(-0.0489f, 0.028f)
                close()
                moveToRelative(20.8975f, 0f)
                lineToRelative(-10.02f, -5.644f)
                verticalLineToRelative(4.1434f)
                lineToRelative(6.4192f, 3.5154f)
                lineToRelative(0.0489f, 0.028f)
                lineToRelative(3.5518f, -2.0427f)
                close()
                moveToRelative(-10.8775f, 13.096f)
                lineToRelative(-6.0056f, -3.2873f)
                verticalLineTo(8.9384f)
                lineToRelative(6.0054f, 3.4525f)
                verticalLineToRelative(6.349f)
                close()
                moveToRelative(0.8575f, 0f)
                lineToRelative(6.0053f, -3.2873f)
                verticalLineTo(8.9384f)
                lineToRelative(-6.0053f, 3.4525f)
                close()
                moveTo(5.9724f, 8.1845f)
                lineToRelative(6.0287f, -3.3015f)
                lineTo(18.03f, 8.1845f)
                lineToRelative(-6.0288f, 3.4665f)
                close()
            }
        }.build()
        return _Webpack!!
    }

@Suppress("ObjectPropertyName")
private var _Webpack: ImageVector? = null

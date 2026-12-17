package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Checkio: ImageVector
    get() {
        if (_Checkio != null) {
            return _Checkio!!
        }
        _Checkio = ImageVector.Builder(
            name = "Checkio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.846f, 8.886f)
                lineTo(24f, 2.932f)
                verticalLineToRelative(13.82f)
                lineTo(9.621f, 21.068f)
                lineTo(0f, 14.09f)
                lineToRelative(3.35f, -9.956f)
                lineToRelative(7.496f, 4.751f)
                verticalLineToRelative(0.001f)
                close()
                moveToRelative(-4.582f, 2.067f)
                lineToRelative(3.923f, -1.768f)
                lineToRelative(-6.065f, -3.85f)
                lineToRelative(2.142f, 5.618f)
                close()
                moveToRelative(-5.393f, 2.44f)
                lineToRelative(4.842f, -2.187f)
                lineToRelative(-2.179f, -5.717f)
                lineToRelative(-2.662f, 7.904f)
                horizontalLineTo(0.871f)
                close()
                moveToRelative(22.526f, 2.54f)
                verticalLineTo(4.256f)
                lineToRelative(-5.96f, 7.37f)
                lineToRelative(5.96f, 4.307f)
                close()
                moveToRelative(-12.865f, 4.233f)
                lineToRelative(12.497f, -3.758f)
                lineToRelative(-5.973f, -4.316f)
                lineToRelative(-6.524f, 8.074f)
                close()
                moveTo(0.94f, 14.029f)
                lineToRelative(8.092f, 5.867f)
                lineToRelative(-3.106f, -8.124f)
                lineTo(0.94f, 14.029f)
                close()
                moveToRelative(21.722f, -9.826f)
                curveToRelative(-5.085f, 2.296f, -10.163f, 4.6f, -15.25f, 6.895f)
                lineToRelative(9.445f, 0.284f)
                lineToRelative(5.805f, -7.178f)
                verticalLineToRelative(-0.001f)
                close()
                moveTo(9.775f, 20.143f)
                lineToRelative(6.608f, -8.173f)
                lineToRelative(-9.844f, -0.29f)
                lineToRelative(3.236f, 8.462f)
                verticalLineToRelative(0.001f)
                close()
            }
        }.build()
        return _Checkio!!
    }

@Suppress("ObjectPropertyName")
private var _Checkio: ImageVector? = null

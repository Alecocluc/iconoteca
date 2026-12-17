package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Paysafe: ImageVector
    get() {
        if (_Paysafe != null) {
            return _Paysafe!!
        }
        _Paysafe = ImageVector.Builder(
            name = "Paysafe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.905f, 12.233f)
                lineToRelative(-7.672f, 7.673f)
                arcToRelative(0.16f, 0.16f, 0f, false, true, -0.115f, 0.047f)
                horizontalLineToRelative(-0.048f)
                arcToRelative(0.162f, 0.162f, 0f, false, true, -0.162f, -0.161f)
                verticalLineToRelative(-7.787f)
                arcToRelative(0.324f, 0.324f, 0f, false, true, -0.094f, 0.228f)
                lineTo(8.188f, 19.86f)
                arcToRelative(0.332f, 0.332f, 0f, false, true, -0.466f, 0f)
                lineTo(0.095f, 12.235f)
                arcToRelative(0.332f, 0.332f, 0f, false, true, 0f, -0.466f)
                lineTo(7.72f, 4.142f)
                arcToRelative(0.334f, 0.334f, 0f, false, true, 0.467f, 0f)
                lineToRelative(7.625f, 7.625f)
                curveToRelative(0.06f, 0.06f, 0.094f, 0.143f, 0.094f, 0.23f)
                verticalLineTo(4.208f)
                curveToRelative(0f, -0.089f, 0.073f, -0.162f, 0.162f, -0.162f)
                horizontalLineToRelative(0.048f)
                curveToRelative(0.043f, 0f, 0.084f, 0.018f, 0.115f, 0.048f)
                lineToRelative(7.672f, 7.672f)
                arcToRelative(0.333f, 0.333f, 0f, false, true, 0.002f, 0.467f)
                close()
            }
        }.build()
        return _Paysafe!!
    }

@Suppress("ObjectPropertyName")
private var _Paysafe: ImageVector? = null

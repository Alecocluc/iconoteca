package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Reactiveresume: ImageVector
    get() {
        if (_Reactiveresume != null) {
            return _Reactiveresume!!
        }
        _Reactiveresume = ImageVector.Builder(
            name = "Reactiveresume",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 3.393f)
                verticalLineToRelative(12.949f)
                horizontalLineToRelative(3.662f)
                verticalLineToRelative(-3.44f)
                horizontalLineToRelative(2f)
                curveToRelative(1.8f, -0.002f, 4.084f, -0.395f, 5.276f, -2.183f)
                curveToRelative(0.468f, -0.716f, 0.703f, -1.56f, 0.703f, -2.535f)
                curveToRelative(0f, -0.986f, -0.235f, -1.836f, -0.704f, -2.551f)
                curveToRelative(-0.468f, -0.728f, -1.135f, -1.284f, -1.998f, -1.666f)
                curveToRelative(-0.85f, -0.382f, -1.836f, -0.574f, -3.02f, -0.574f)
                horizontalLineTo(0f)
                close()
                moveToRelative(3.662f, 2.886f)
                horizontalLineToRelative(2.035f)
                curveToRelative(0.765f, 0f, 1.331f, 0.167f, 1.701f, 0.5f)
                curveToRelative(0.382f, 0.332f, 0.575f, 0.8f, 0.575f, 1.405f)
                curveToRelative(0f, 0.592f, -0.193f, 1.055f, -0.575f, 1.388f)
                curveToRelative(-0.37f, 0.333f, -0.936f, 0.5f, -1.7f, 0.5f)
                horizontalLineTo(3.661f)
                verticalLineTo(6.28f)
                close()
                moveToRelative(8.906f, 4.301f)
                lineToRelative(3.764f, 5.012f)
                lineToRelative(-3.764f, 5.015f)
                horizontalLineToRelative(3.92f)
                lineToRelative(1.795f, -2.388f)
                lineToRelative(1.795f, 2.388f)
                horizontalLineTo(24f)
                lineTo(16.488f, 10.58f)
                horizontalLineToRelative(-3.92f)
                close()
                moveToRelative(7.51f, 0f)
                lineToRelative(-1.369f, 1.834f)
                lineToRelative(1.969f, 2.61f)
                lineTo(24f, 10.58f)
                horizontalLineToRelative(-3.922f)
                close()
                moveTo(9.096f, 12.912f)
                reflectiveCurveToRelative(-1.496f, 0.628f, -3.467f, 0.604f)
                lineToRelative(2.115f, 2.826f)
                horizontalLineToRelative(3.92f)
                lineToRelative(-2.568f, -3.43f)
                close()
            }
        }.build()
        return _Reactiveresume!!
    }

@Suppress("ObjectPropertyName")
private var _Reactiveresume: ImageVector? = null

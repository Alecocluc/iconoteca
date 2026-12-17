package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Twinmotion: ImageVector
    get() {
        if (_Twinmotion != null) {
            return _Twinmotion!!
        }
        _Twinmotion = ImageVector.Builder(
            name = "Twinmotion",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0.1175f)
                curveTo(7.08f, 0.1175f, 2.8508f, 3.0792f, 0.9994f, 7.3172f)
                horizontalLineToRelative(15.7994f)
                verticalLineToRelative(0.0045f)
                lineToRelative(-2.364f, 16.5475f)
                curveTo(19.8947f, 22.7444f, 24f, 17.9096f, 24f, 12.1175f)
                horizontalLineToRelative(-6.261f)
                lineToRelative(0.6875f, -4.8003f)
                horizontalLineToRelative(4.5741f)
                curveTo(21.1484f, 3.0784f, 16.9208f, 0.1175f, 12f, 0.1175f)
                moveToRelative(-12f, 12f)
                curveToRelative(0f, 5.8163f, 4.1393f, 10.666f, 9.6331f, 11.765f)
                lineToRelative(1.681f, -11.765f)
                close()
            }
        }.build()
        return _Twinmotion!!
    }

@Suppress("ObjectPropertyName")
private var _Twinmotion: ImageVector? = null

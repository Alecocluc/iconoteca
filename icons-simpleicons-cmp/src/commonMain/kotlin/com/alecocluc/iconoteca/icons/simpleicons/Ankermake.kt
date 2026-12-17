package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ankermake: ImageVector
    get() {
        if (_Ankermake != null) {
            return _Ankermake!!
        }
        _Ankermake = ImageVector.Builder(
            name = "Ankermake",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.35f, 10.462f)
                lineToRelative(3.075f, 3.122f)
                curveToRelative(0.187f, 0.187f, 0.187f, 0.42f, 0f, 0.606f)
                lineToRelative(-3.122f, 3.123f)
                curveToRelative(-0.186f, 0.186f, -0.42f, 0.186f, -0.606f, 0f)
                lineTo(8.575f, 14.19f)
                curveToRelative(-0.187f, -0.186f, -0.187f, -0.419f, 0f, -0.606f)
                lineToRelative(3.169f, -3.122f)
                curveToRelative(0.186f, -0.186f, 0.419f, -0.186f, 0.606f, 0f)
                close()
                moveToRelative(-1.585f, -1.584f)
                curveToRelative(0.14f, 0.186f, 0.14f, 0.419f, -0.047f, 0.605f)
                lineToRelative(-3.122f, 3.123f)
                curveToRelative(-0.186f, 0.186f, -0.419f, 0.186f, -0.606f, 0f)
                lineToRelative(-1.724f, -1.724f)
                verticalLineToRelative(12.675f)
                horizontalLineTo(0f)
                verticalLineTo(0.443f)
                horizontalLineToRelative(2.33f)
                lineToRelative(8.435f, 8.435f)
                close()
                moveTo(21.717f, 0.443f)
                horizontalLineTo(24f)
                verticalLineToRelative(23.114f)
                horizontalLineToRelative(-5.266f)
                verticalLineTo(10.882f)
                lineToRelative(-1.724f, 1.724f)
                curveToRelative(-0.187f, 0.186f, -0.42f, 0.186f, -0.606f, 0f)
                lineToRelative(-3.122f, -3.123f)
                curveToRelative(-0.187f, -0.186f, -0.187f, -0.419f, 0f, -0.605f)
                lineTo(21.717f, 0.443f)
                close()
            }
        }.build()
        return _Ankermake!!
    }

@Suppress("ObjectPropertyName")
private var _Ankermake: ImageVector? = null

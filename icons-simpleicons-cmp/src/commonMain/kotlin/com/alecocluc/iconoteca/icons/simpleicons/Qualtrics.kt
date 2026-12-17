package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qualtrics: ImageVector
    get() {
        if (_Qualtrics != null) {
            return _Qualtrics!!
        }
        _Qualtrics = ImageVector.Builder(
            name = "Qualtrics",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.14f, 5.518f)
                lineToRelative(-2.695f, 9.538f)
                horizontalLineToRelative(-0.034f)
                lineToRelative(-2.89f, -9.538f)
                horizontalLineTo(8.125f)
                lineToRelative(-2.19f, 3.893f)
                lineToRelative(-2.318f, -3.893f)
                horizontalLineTo(0.368f)
                lineToRelative(3.78f, 6.116f)
                lineTo(0f, 18.486f)
                horizontalLineToRelative(2.993f)
                lineToRelative(2.66f, -4.534f)
                lineToRelative(2.755f, 4.534f)
                horizontalLineToRelative(4.906f)
                verticalLineToRelative(-8.99f)
                horizontalLineToRelative(0.034f)
                quadToRelative(0.102f, 0.564f, 0.195f, 0.966f)
                quadToRelative(0.093f, 0.402f, 0.175f, 0.744f)
                curveToRelative(0.057f, 0.228f, 0.118f, 0.445f, 0.184f, 0.65f)
                curveToRelative(0.065f, 0.206f, 0.132f, 0.43f, 0.2f, 0.677f)
                lineToRelative(1.926f, 5.949f)
                horizontalLineToRelative(2.523f)
                lineToRelative(1.942f, -5.95f)
                quadToRelative(0.213f, -0.718f, 0.398f, -1.385f)
                arcToRelative(14.544f, 14.544f, 0f, false, false, 0.32f, -1.506f)
                horizontalLineToRelative(0.035f)
                verticalLineToRelative(8.845f)
                horizontalLineTo(24f)
                verticalLineTo(5.514f)
                close()
                moveTo(7.373f, 11.651f)
                lineToRelative(3.383f, -5.616f)
                verticalLineToRelative(11.118f)
                close()
            }
        }.build()
        return _Qualtrics!!
    }

@Suppress("ObjectPropertyName")
private var _Qualtrics: ImageVector? = null

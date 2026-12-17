package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Devpost: ImageVector
    get() {
        if (_Devpost != null) {
            return _Devpost!!
        }
        _Devpost = ImageVector.Builder(
            name = "Devpost",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.002f, 1.61f)
                lineTo(0f, 12.004f)
                lineTo(6.002f, 22.39f)
                horizontalLineToRelative(11.996f)
                lineTo(24f, 12.004f)
                lineTo(17.998f, 1.61f)
                close()
                moveToRelative(1.593f, 4.084f)
                horizontalLineToRelative(3.947f)
                curveToRelative(3.605f, 0f, 6.276f, 1.695f, 6.276f, 6.31f)
                curveToRelative(0f, 4.436f, -3.21f, 6.302f, -6.456f, 6.302f)
                horizontalLineTo(7.595f)
                close()
                moveToRelative(2.517f, 2.449f)
                verticalLineToRelative(7.714f)
                horizontalLineToRelative(1.241f)
                curveToRelative(2.646f, 0f, 3.862f, -1.55f, 3.862f, -3.861f)
                curveToRelative(0.009f, -2.569f, -1.096f, -3.853f, -3.767f, -3.853f)
                close()
            }
        }.build()
        return _Devpost!!
    }

@Suppress("ObjectPropertyName")
private var _Devpost: ImageVector? = null

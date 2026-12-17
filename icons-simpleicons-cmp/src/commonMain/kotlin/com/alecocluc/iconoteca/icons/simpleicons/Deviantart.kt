package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Deviantart: ImageVector
    get() {
        if (_Deviantart != null) {
            return _Deviantart!!
        }
        _Deviantart = ImageVector.Builder(
            name = "Deviantart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.207f, 4.794f)
                lineToRelative(0.23f, -0.43f)
                verticalLineTo(0f)
                horizontalLineTo(15.07f)
                lineToRelative(-0.436f, 0.44f)
                lineToRelative(-2.058f, 3.925f)
                lineToRelative(-0.646f, 0.436f)
                horizontalLineTo(4.58f)
                verticalLineToRelative(5.993f)
                horizontalLineToRelative(4.04f)
                lineToRelative(0.36f, 0.436f)
                lineToRelative(-4.175f, 7.98f)
                lineToRelative(-0.24f, 0.43f)
                verticalLineTo(24f)
                horizontalLineTo(8.93f)
                lineToRelative(0.436f, -0.44f)
                lineToRelative(2.07f, -3.925f)
                lineToRelative(0.644f, -0.436f)
                horizontalLineToRelative(7.35f)
                verticalLineToRelative(-5.993f)
                horizontalLineToRelative(-4.05f)
                lineToRelative(-0.36f, -0.438f)
                lineToRelative(4.186f, -7.977f)
                close()
            }
        }.build()
        return _Deviantart!!
    }

@Suppress("ObjectPropertyName")
private var _Deviantart: ImageVector? = null

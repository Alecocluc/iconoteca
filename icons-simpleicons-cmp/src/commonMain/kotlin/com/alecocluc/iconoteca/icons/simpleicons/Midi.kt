package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Midi: ImageVector
    get() {
        if (_Midi != null) {
            return _Midi!!
        }
        _Midi = ImageVector.Builder(
            name = "Midi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.775f, 7.517f)
                horizontalLineTo(24f)
                verticalLineToRelative(8.966f)
                horizontalLineToRelative(-2.225f)
                close()
                moveToRelative(-8.562f, 0f)
                horizontalLineToRelative(6.506f)
                curveToRelative(0.66f, 0f, 1.045f, 0.57f, 1.045f, 1.247f)
                verticalLineToRelative(6.607f)
                curveToRelative(0f, 0.84f, -0.35f, 1.112f, -1.112f, 1.112f)
                horizontalLineToRelative(-6.439f)
                verticalLineToRelative(-5.696f)
                horizontalLineToRelative(2.225f)
                verticalLineToRelative(3.505f)
                horizontalLineToRelative(3.135f)
                verticalLineTo(9.54f)
                horizontalLineToRelative(-5.36f)
                close()
                moveToRelative(-3.235f, 0f)
                horizontalLineToRelative(2.19f)
                verticalLineToRelative(8.966f)
                horizontalLineToRelative(-2.19f)
                close()
                moveTo(0f, 7.517f)
                horizontalLineToRelative(7.854f)
                curveToRelative(0.66f, 0f, 1.045f, 0.57f, 1.045f, 1.247f)
                verticalLineToRelative(7.72f)
                horizontalLineTo(6.708f)
                verticalLineTo(9.774f)
                horizontalLineTo(5.427f)
                verticalLineToRelative(6.708f)
                horizontalLineTo(3.438f)
                verticalLineTo(9.775f)
                horizontalLineTo(2.191f)
                verticalLineToRelative(6.708f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Midi!!
    }

@Suppress("ObjectPropertyName")
private var _Midi: ImageVector? = null

package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cncf: ImageVector
    get() {
        if (_Cncf != null) {
            return _Cncf!!
        }
        _Cncf = ImageVector.Builder(
            name = "Cncf",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(8.004f)
                close()
                moveToRelative(3.431f, 3.431f)
                horizontalLineToRelative(4.544f)
                lineToRelative(0.029f, 0.023f)
                lineToRelative(4.544f, 4.544f)
                horizontalLineToRelative(3.03f)
                lineToRelative(-4.572f, -4.567f)
                horizontalLineToRelative(9.569f)
                verticalLineToRelative(9.563f)
                lineToRelative(-0.789f, -0.782f)
                lineToRelative(-3.784f, -3.79f)
                verticalLineToRelative(3.03f)
                lineToRelative(2.271f, 2.272f)
                lineToRelative(2.272f, 2.272f)
                lineToRelative(0.029f, 0.03f)
                verticalLineToRelative(4.543f)
                horizontalLineToRelative(-4.55f)
                lineToRelative(-0.023f, -0.023f)
                lineToRelative(-2.272f, -2.278f)
                lineToRelative(-2.272f, -2.272f)
                horizontalLineTo(8.427f)
                lineToRelative(3.785f, 3.79f)
                lineToRelative(0.782f, 0.783f)
                horizontalLineTo(3.43f)
                verticalLineToRelative(-9.563f)
                lineToRelative(4.573f, 4.567f)
                verticalLineToRelative(-3.031f)
                lineToRelative(-4.55f, -4.544f)
                lineToRelative(-0.023f, -0.023f)
                close()
            }
        }.build()
        return _Cncf!!
    }

@Suppress("ObjectPropertyName")
private var _Cncf: ImageVector? = null

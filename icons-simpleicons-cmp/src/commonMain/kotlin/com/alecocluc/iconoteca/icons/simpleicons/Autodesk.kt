package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Autodesk: ImageVector
    get() {
        if (_Autodesk != null) {
            return _Autodesk!!
        }
        _Autodesk = ImageVector.Builder(
            name = "Autodesk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0.129f, 20.202f)
                lineToRelative(14.7f, -9.136f)
                horizontalLineToRelative(7.625f)
                curveToRelative(0.235f, 0f, 0.445f, 0.188f, 0.445f, 0.445f)
                curveToRelative(0f, 0.21f, -0.092f, 0.305f, -0.21f, 0.375f)
                lineToRelative(-7.222f, 4.323f)
                curveToRelative(-0.47f, 0.283f, -0.633f, 0.845f, -0.633f, 1.265f)
                lineToRelative(-0.008f, 2.725f)
                horizontalLineTo(24f)
                verticalLineTo(4.362f)
                arcToRelative(0.561f, 0.561f, 0f, false, false, -0.585f, -0.562f)
                horizontalLineToRelative(-8.752f)
                lineTo(0f, 12.893f)
                verticalLineTo(20.2f)
                horizontalLineToRelative(0.129f)
                close()
            }
        }.build()
        return _Autodesk!!
    }

@Suppress("ObjectPropertyName")
private var _Autodesk: ImageVector? = null

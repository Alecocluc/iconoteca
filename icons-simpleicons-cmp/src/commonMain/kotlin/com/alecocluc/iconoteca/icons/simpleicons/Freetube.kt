package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Freetube: ImageVector
    get() {
        if (_Freetube != null) {
            return _Freetube!!
        }
        _Freetube = ImageVector.Builder(
            name = "Freetube",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.7066f, 0f)
                curveToRelative(0.9f, 0f, 1.6294f, 0.7295f, 1.6294f, 1.6294f)
                verticalLineTo(24f)
                horizontalLineTo(4.0993f)
                arcToRelative(4.0988f, 4.0988f, 0f, false, true, -2.8986f, -1.2007f)
                arcTo(4.0988f, 4.0988f, 0f, false, true, 0f, 19.9007f)
                verticalLineTo(1.6294f)
                curveTo(0f, 0.7294f, 0.7295f, 0f, 1.6294f, 0f)
                close()
                moveTo(24f, 0f)
                verticalLineToRelative(1.9409f)
                arcToRelative(4.3951f, 4.3951f, 0f, false, true, -4.3951f, 4.3951f)
                horizontalLineTo(9.0053f)
                curveToRelative(-0.891f, 0f, -1.6133f, -0.7223f, -1.6133f, -1.6133f)
                verticalLineTo(1.6133f)
                curveTo(7.392f, 0.7223f, 8.1143f, 0f, 9.0053f, 0f)
                close()
                moveToRelative(-6.7817f, 11.734f)
                arcToRelative(0.618f, 0.618f, 0f, false, true, 0f, 1.108f)
                lineToRelative(-8.9022f, 4.412f)
                arcToRelative(0.64f, 0.64f, 0f, false, true, -0.9241f, -0.5734f)
                verticalLineTo(7.8954f)
                arcToRelative(0.64f, 0.64f, 0f, false, true, 0.9241f, -0.5734f)
                close()
            }
        }.build()
        return _Freetube!!
    }

@Suppress("ObjectPropertyName")
private var _Freetube: ImageVector? = null

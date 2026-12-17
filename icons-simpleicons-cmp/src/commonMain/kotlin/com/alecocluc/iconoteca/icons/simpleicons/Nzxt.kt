package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nzxt: ImageVector
    get() {
        if (_Nzxt != null) {
            return _Nzxt!!
        }
        _Nzxt = ImageVector.Builder(
            name = "Nzxt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.763f, 8.936f)
                lineToRelative(2.101f, 3.04f)
                lineToRelative(-0.002f, -3.04f)
                horizontalLineToRelative(1.773f)
                verticalLineToRelative(6.128f)
                horizontalLineTo(3.99f)
                lineToRelative(-2.218f, -3.227f)
                verticalLineToRelative(3.227f)
                horizontalLineTo(0f)
                verticalLineTo(8.936f)
                close()
                moveToRelative(22.237f, 0f)
                verticalLineToRelative(1.614f)
                horizontalLineToRelative(-1.612f)
                verticalLineToRelative(4.514f)
                horizontalLineToRelative(-1.883f)
                verticalLineTo(10.55f)
                horizontalLineToRelative(-1.611f)
                verticalLineTo(8.936f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-9.598f, 0f)
                lineToRelative(0.996f, 1.573f)
                lineToRelative(1.061f, -1.573f)
                horizontalLineToRelative(1.947f)
                lineToRelative(-1.98f, 3.034f)
                lineToRelative(2.013f, 3.094f)
                horizontalLineToRelative(-2.063f)
                lineToRelative(-1.005f, -1.558f)
                lineToRelative(-0.99f, 1.558f)
                horizontalLineToRelative(-2.015f)
                lineToRelative(1.975f, -3.038f)
                lineToRelative(-2.004f, -3.09f)
                horizontalLineToRelative(2.065f)
                close()
                moveToRelative(-2.652f, 0f)
                lineTo(9.327f, 13.51f)
                horizontalLineToRelative(2.372f)
                verticalLineToRelative(1.554f)
                horizontalLineTo(6.573f)
                lineToRelative(2.379f, -4.584f)
                horizontalLineTo(6.704f)
                verticalLineTo(8.936f)
                horizontalLineToRelative(5.046f)
                close()
            }
        }.build()
        return _Nzxt!!
    }

@Suppress("ObjectPropertyName")
private var _Nzxt: ImageVector? = null

package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wasmer: ImageVector
    get() {
        if (_Wasmer != null) {
            return _Wasmer!!
        }
        _Wasmer = ImageVector.Builder(
            name = "Wasmer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.111f, 3.537f)
                curveToRelative(-0.011f, 0.822f, -0.5f, 1.208f, -1.111f, 0.86f)
                curveToRelative(-0.611f, -0.353f, -1.106f, -1.307f, -1.111f, -2.146f)
                lineTo(12f, 0f)
                verticalLineToRelative(4.651f)
                lineToRelative(5.561f, 3.222f)
                lineToRelative(0.55f, 0.32f)
                verticalLineToRelative(7.763f)
                lineTo(22f, 18.206f)
                verticalLineTo(5.794f)
                lineToRelative(-3.889f, -2.256f)
                close()
                moveToRelative(-5f, 3.034f)
                curveToRelative(-0.011f, 0.822f, -0.5f, 1.208f, -1.111f, 0.86f)
                curveToRelative(-0.611f, -0.352f, -1.106f, -1.307f, -1.111f, -2.145f)
                lineToRelative(-3.89f, -2.252f)
                verticalLineTo(7.41f)
                lineToRelative(5.562f, 3.222f)
                lineToRelative(0.55f, 0.32f)
                verticalLineToRelative(8.038f)
                lineTo(17f, 21.241f)
                verticalLineTo(8.828f)
                lineTo(13.11f, 6.57f)
                close()
                moveToRelative(-5f, 2.759f)
                curveToRelative(-0.011f, 0.822f, -0.5f, 1.208f, -1.111f, 0.86f)
                curveToRelative(-0.611f, -0.353f, -1.106f, -1.307f, -1.111f, -2.146f)
                lineTo(2f, 5.794f)
                verticalLineToRelative(12.413f)
                lineTo(12f, 24f)
                verticalLineTo(11.586f)
                lineTo(8.111f, 9.33f)
                close()
            }
        }.build()
        return _Wasmer!!
    }

@Suppress("ObjectPropertyName")
private var _Wasmer: ImageVector? = null

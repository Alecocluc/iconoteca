package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Citrix: ImageVector
    get() {
        if (_Citrix != null) {
            return _Citrix!!
        }
        _Citrix = ImageVector.Builder(
            name = "Citrix",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.983f, 0f)
                arcToRelative(1.78f, 1.78f, 0f, false, false, -1.78f, 1.78f)
                arcToRelative(1.78f, 1.78f, 0f, false, false, 1.78f, 1.78f)
                arcToRelative(1.78f, 1.78f, 0f, false, false, 1.78f, -1.78f)
                arcTo(1.78f, 1.78f, 0f, false, false, 11.983f, 0f)
                close()
                moveTo(5.17f, 5.991f)
                arcToRelative(1.026f, 1.026f, 0f, false, false, -1.095f, 1.027f)
                curveToRelative(0f, 0.308f, 0.136f, 0.616f, 0.376f, 0.822f)
                lineToRelative(6.162f, 7.086f)
                lineToRelative(-6.401f, 7.258f)
                arcToRelative(1.084f, 1.084f, 0f, false, false, -0.309f, 0.787f)
                curveToRelative(0f, 0.582f, 0.48f, 1.027f, 1.062f, 1.027f)
                curveToRelative(0.342f, 0f, 0.684f, -0.17f, 0.89f, -0.444f)
                lineToRelative(6.128f, -7.19f)
                lineToRelative(6.162f, 7.19f)
                curveToRelative(0.205f, 0.274f, 0.547f, 0.444f, 0.89f, 0.444f)
                curveToRelative(0.582f, 0.035f, 1.062f, -0.445f, 1.062f, -1.027f)
                arcToRelative(1.14f, 1.14f, 0f, false, false, -0.309f, -0.787f)
                lineToRelative(-6.402f, -7.258f)
                lineToRelative(6.162f, -7.086f)
                curveToRelative(0.24f, -0.206f, 0.377f, -0.514f, 0.377f, -0.822f)
                verticalLineToRelative(-0.034f)
                curveToRelative(0f, -0.582f, -0.513f, -1.027f, -1.095f, -0.993f)
                curveToRelative(-0.343f, 0f, -0.65f, 0.171f, -0.856f, 0.445f)
                lineToRelative(-5.957f, 7.018f)
                lineTo(6.06f, 6.436f)
                arcToRelative(1.07f, 1.07f, 0f, false, false, -0.855f, -0.445f)
                close()
            }
        }.build()
        return _Citrix!!
    }

@Suppress("ObjectPropertyName")
private var _Citrix: ImageVector? = null

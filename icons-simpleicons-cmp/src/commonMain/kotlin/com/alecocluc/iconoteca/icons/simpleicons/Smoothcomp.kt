package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Smoothcomp: ImageVector
    get() {
        if (_Smoothcomp != null) {
            return _Smoothcomp!!
        }
        _Smoothcomp = ImageVector.Builder(
            name = "Smoothcomp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.3415f, 0f)
                curveTo(2.845f, 0f, 0f, 2.8445f, 0f, 6.3415f)
                verticalLineToRelative(11.3166f)
                curveTo(0f, 21.155f, 2.8449f, 24f, 6.3415f, 24f)
                horizontalLineToRelative(11.317f)
                curveTo(21.155f, 24f, 24f, 21.155f, 24f, 17.658f)
                verticalLineTo(6.3416f)
                curveTo(24f, 2.845f, 21.155f, 0f, 17.6585f, 0f)
                close()
                moveToRelative(0f, 2.1493f)
                horizontalLineToRelative(11.317f)
                curveToRelative(2.3117f, 0f, 4.1922f, 1.8805f, 4.1922f, 4.1922f)
                verticalLineToRelative(11.3166f)
                curveToRelative(0f, 2.3118f, -1.8805f, 4.1923f, -4.1922f, 4.1923f)
                horizontalLineTo(6.3415f)
                curveToRelative(-2.3117f, 0f, -4.1922f, -1.8802f, -4.1922f, -4.1923f)
                verticalLineTo(6.3415f)
                curveToRelative(0f, -2.3117f, 1.8805f, -4.1922f, 4.1922f, -4.1922f)
                close()
                moveTo(7.06f, 5.638f)
                curveToRelative(-0.7632f, 0f, -1.3842f, 0.6211f, -1.3842f, 1.3843f)
                verticalLineToRelative(10.0035f)
                curveToRelative(0f, 0.7629f, 0.621f, 1.384f, 1.3842f, 1.384f)
                horizontalLineToRelative(10.0047f)
                curveToRelative(0.7628f, 0f, 1.3835f, -0.6208f, 1.3835f, -1.3836f)
                verticalLineTo(7.022f)
                curveToRelative(0f, -0.37f, -0.1443f, -0.7174f, -0.4057f, -0.9788f)
                arcToRelative(1.3745f, 1.3745f, 0f, false, false, -0.9786f, -0.405f)
                close()
                moveToRelative(0.765f, 2.1493f)
                horizontalLineToRelative(8.474f)
                verticalLineToRelative(8.4735f)
                horizontalLineTo(7.825f)
                close()
            }
        }.build()
        return _Smoothcomp!!
    }

@Suppress("ObjectPropertyName")
private var _Smoothcomp: ImageVector? = null

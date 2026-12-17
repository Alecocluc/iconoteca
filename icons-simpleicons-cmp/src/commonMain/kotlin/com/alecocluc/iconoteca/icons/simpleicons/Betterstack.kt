package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Betterstack: ImageVector
    get() {
        if (_Betterstack != null) {
            return _Betterstack!!
        }
        _Betterstack = ImageVector.Builder(
            name = "Betterstack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0.7792f, 10.7479f)
                lineToRelative(-0.7654f, 6.6384f)
                arcToRelative(2.0957f, 2.0957f, 0f, false, false, 0.696f, 1.8122f)
                lineToRelative(1.8965f, 1.672f)
                curveToRelative(0.6494f, 0.5725f, 1.658f, 0.0145f, 1.5185f, -0.84f)
                lineTo(2.6039f, 10.705f)
                curveToRelative(-0.1723f, -1.056f, -1.7022f, -1.02f, -1.8247f, 0.0429f)
                close()
                moveToRelative(12.3733f, 8.714f)
                lineTo(8.63f, 6.431f)
                curveToRelative(-0.5023f, -1.4472f, -2.6082f, -1.3845f, -3.0203f, 0.0898f)
                lineToRelative(-1.376f, 4.9234f)
                curveToRelative(-0.156f, 0.559f, -0.216f, 0.8822f, 0.0005f, 1.4212f)
                horizontalLineToRelative(0.5225f)
                lineToRelative(1.8993f, 6.0694f)
                curveToRelative(0.294f, 0.7324f, 0.9017f, 1.3009f, 1.6611f, 1.5538f)
                lineToRelative(2.8315f, 0.9435f)
                curveToRelative(1.2417f, 0.4137f, 2.4268f, -0.7513f, 2.004f, -1.97f)
                close()
                moveToRelative(10.6297f, -1.0332f)
                lineTo(15.7907f, 3.4433f)
                curveToRelative(-0.6971f, -1.3072f, -2.5779f, -1.2727f, -3.227f, 0.0589f)
                lineToRelative(-1.9652f, 3.9555f)
                curveToRelative(-0.2375f, 0.487f, -0.1274f, 0.6608f, 0.07f, 0.9435f)
                curveToRelative(0.1585f, 0.2268f, 0.526f, 0.2447f, 0.6758f, 0.012f)
                curveToRelative(0.147f, -0.2287f, 0.488f, -0.2076f, 0.6058f, 0.0375f)
                lineToRelative(5.1379f, 10.687f)
                arcToRelative(2.735f, 2.735f, 0f, false, false, 2.1416f, 1.6016f)
                lineToRelative(2.7183f, 0.3476f)
                curveToRelative(1.4628f, 0.1924f, 2.5299f, -1.3539f, 1.8343f, -2.6582f)
                close()
            }
        }.build()
        return _Betterstack!!
    }

@Suppress("ObjectPropertyName")
private var _Betterstack: ImageVector? = null

package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kucoin: ImageVector
    get() {
        if (_Kucoin != null) {
            return _Kucoin!!
        }
        _Kucoin = ImageVector.Builder(
            name = "Kucoin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.928f, 11.996f)
                lineToRelative(7.122f, 7.122f)
                lineToRelative(4.49f, -4.49f)
                arcToRelative(2.004f, 2.004f, 0f, false, true, 2.865f, 0f)
                arcToRelative(2.004f, 2.004f, 0f, false, true, 0f, 2.865f)
                lineToRelative(-5.918f, 5.918f)
                arcToRelative(2.058f, 2.058f, 0f, false, true, -2.883f, 0f)
                lineToRelative(-8.541f, -8.542f)
                verticalLineToRelative(5.07f)
                arcToRelative(2.034f, 2.034f, 0f, true, true, -4.07f, 0f)
                verticalLineTo(4.043f)
                arcToRelative(2.034f, 2.034f, 0f, true, true, 4.07f, 0f)
                verticalLineToRelative(5.088f)
                lineTo(13.604f, 0.589f)
                arcToRelative(2.058f, 2.058f, 0f, false, true, 2.883f, 0f)
                lineToRelative(5.918f, 5.918f)
                curveToRelative(0.785f, 0.803f, 0.785f, 2.088f, 0f, 2.865f)
                curveToRelative(-0.804f, 0.785f, -2.089f, 0.785f, -2.865f, 0f)
                lineToRelative(-4.49f, -4.49f)
                close()
                moveTo(15.05f, 9.96f)
                arcToRelative(2.038f, 2.038f, 0f, false, false, -2.053f, 2.035f)
                curveToRelative(0f, 1.133f, 0.902f, 2.052f, 2.035f, 2.052f)
                arcToRelative(2.038f, 2.038f, 0f, false, false, 2.053f, -2.035f)
                verticalLineToRelative(-0.018f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, -2.035f, -2.034f)
                close()
            }
        }.build()
        return _Kucoin!!
    }

@Suppress("ObjectPropertyName")
private var _Kucoin: ImageVector? = null

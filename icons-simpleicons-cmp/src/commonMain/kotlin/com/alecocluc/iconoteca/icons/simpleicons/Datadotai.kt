package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Datadotai: ImageVector
    get() {
        if (_Datadotai != null) {
            return _Datadotai!!
        }
        _Datadotai = ImageVector.Builder(
            name = "Datadotai",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.12f, 1.744f)
                lineTo(0.015f, 10.009f)
                lineTo(0f, 10.023f)
                lineToRelative(11.986f, 12.219f)
                lineToRelative(0.014f, 0.015f)
                lineToRelative(11.986f, -12.22f)
                lineToRelative(0.014f, -0.014f)
                lineToRelative(-8.115f, -8.273f)
                lineToRelative(-0.006f, -0.006f)
                close()
                moveToRelative(1.207f, 1.02f)
                horizontalLineToRelative(5.326f)
                lineTo(11.99f, 5.41f)
                close()
                moveToRelative(3.422f, 3.43f)
                lineToRelative(3.027f, -3.053f)
                lineTo(22.081f, 9.5f)
                horizontalLineToRelative(-6.054f)
                close()
                moveTo(8.211f, 3.14f)
                lineToRelative(3.04f, 3.072f)
                lineTo(7.999f, 9.5f)
                horizontalLineToRelative(-6.08f)
                close()
                moveToRelative(0.62f, 6.977f)
                lineTo(12f, 6.876f)
                lineToRelative(3.169f, 3.242f)
                lineTo(12f, 19.842f)
                close()
                moveToRelative(7.328f, 0.402f)
                horizontalLineToRelative(5.862f)
                lineToRelative(-8.793f, 9.005f)
                close()
                moveToRelative(-14.24f, 0f)
                horizontalLineToRelative(5.915f)
                lineToRelative(2.958f, 9.006f)
                close()
            }
        }.build()
        return _Datadotai!!
    }

@Suppress("ObjectPropertyName")
private var _Datadotai: ImageVector? = null

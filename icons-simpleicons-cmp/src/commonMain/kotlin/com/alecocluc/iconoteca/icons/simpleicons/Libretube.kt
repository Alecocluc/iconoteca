package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Libretube: ImageVector
    get() {
        if (_Libretube != null) {
            return _Libretube!!
        }
        _Libretube = ImageVector.Builder(
            name = "Libretube",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.12f, 0f)
                curveToRelative(-0.2688f, 0.004f, -0.5138f, 0.2196f, -0.5138f, 0.5206f)
                verticalLineToRelative(4.9981f)
                curveToRelative(0f, 0.1875f, 0.1009f, 0.3604f, 0.2641f, 0.4525f)
                lineToRelative(9.8769f, 5.5768f)
                curveToRelative(0.3522f, 0.199f, 0.3522f, 0.7062f, 0f, 0.9051f)
                lineTo(1.8703f, 18.03f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, -0.264f, 0.4526f)
                verticalLineToRelative(4.997f)
                curveToRelative(0f, 0.4016f, 0.436f, 0.6514f, 0.7824f, 0.4484f)
                lineTo(22.207f, 12.3121f)
                arcToRelative(0.3777f, 0.3777f, 0f, false, false, -0.0003f, -0.652f)
                lineTo(2.3883f, 0.072f)
                arcTo(0.516f, 0.516f, 0f, false, false, 2.1199f, 0f)
                close()
                moveToRelative(-0.005f, 7.9458f)
                curveToRelative(-0.2671f, 0.006f, -0.5088f, 0.2216f, -0.5088f, 0.5203f)
                verticalLineToRelative(7.056f)
                curveToRelative(0f, 0.3982f, 0.4296f, 0.6484f, 0.776f, 0.452f)
                lineToRelative(6.222f, -3.528f)
                curveToRelative(0.3512f, -0.199f, 0.3512f, -0.705f, 0f, -0.904f)
                lineToRelative(-6.222f, -3.528f)
                arcToRelative(0.515f, 0.515f, 0f, false, false, -0.2674f, -0.0683f)
                close()
            }
        }.build()
        return _Libretube!!
    }

@Suppress("ObjectPropertyName")
private var _Libretube: ImageVector? = null

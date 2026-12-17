package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Suzuki: ImageVector
    get() {
        if (_Suzuki != null) {
            return _Suzuki!!
        }
        _Suzuki = ImageVector.Builder(
            name = "Suzuki",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.369f, 19.995f)
                curveTo(13.51f, 22.39f, 12f, 24f, 12f, 24f)
                lineTo(0.105f, 15.705f)
                reflectiveCurveToRelative(5.003f, -3.715f, 9.186f, -0.87f)
                lineToRelative(5.61f, 3.882f)
                lineToRelative(0.683f, -0.453f)
                lineTo(0.106f, 7.321f)
                reflectiveCurveToRelative(2.226f, -0.65f, 6.524f, -3.315f)
                curveTo(10.49f, 1.609f, 12f, 0f, 12f, 0f)
                lineToRelative(11.895f, 8.296f)
                reflectiveCurveToRelative(-5.003f, 3.715f, -9.187f, 0.87f)
                lineTo(9.1f, 5.281f)
                lineToRelative(-0.683f, 0.454f)
                lineTo(23.893f, 16.68f)
                reflectiveCurveToRelative(-2.224f, 0.649f, -6.524f, 3.315f)
                close()
            }
        }.build()
        return _Suzuki!!
    }

@Suppress("ObjectPropertyName")
private var _Suzuki: ImageVector? = null

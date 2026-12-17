package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Securityscorecard: ImageVector
    get() {
        if (_Securityscorecard != null) {
            return _Securityscorecard!!
        }
        _Securityscorecard = ImageVector.Builder(
            name = "Securityscorecard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.3696f, 2.5006f)
                lineTo(12.0006f, 5f)
                lineTo(7.6303f, 7.5006f)
                verticalLineToRelative(-5f)
                lineTo(12.0006f, 0f)
                close()
                moveToRelative(6.1177f, 3.499f)
                lineToRelative(0.0028f, 4.986f)
                lineToRelative(-8.7282f, -4.9929f)
                lineToRelative(4.3564f, -2.4923f)
                close()
                moveToRelative(-4.369f, 9.5085f)
                lineToRelative(-0.0014f, 4.9972f)
                lineToRelative(4.3774f, -2.5007f)
                lineToRelative(-0.0028f, -5.018f)
                lineToRelative(-4.3732f, -2.502f)
                close()
                moveTo(7.6274f, 21.502f)
                lineTo(12.0006f, 24f)
                lineToRelative(4.369f, -2.4952f)
                verticalLineToRelative(-4.9972f)
                close()
                moveTo(7.6303f, 9.5f)
                verticalLineToRelative(5.0014f)
                lineToRelative(4.3703f, 2.4992f)
                lineToRelative(4.369f, -2.4937f)
                verticalLineTo(9.5001f)
                lineToRelative(-4.369f, -2.4993f)
                close()
                moveToRelative(-6.1248f, 8.5044f)
                lineToRelative(0.0028f, -5.0055f)
                lineToRelative(8.7464f, 5.0027f)
                lineToRelative(-4.376f, 2.5008f)
                close()
                moveToRelative(4.376f, -14.504f)
                lineTo(1.5125f, 6.001f)
                lineToRelative(-0.0028f, 4.9985f)
                lineToRelative(4.3718f, 2.502f)
                close()
            }
        }.build()
        return _Securityscorecard!!
    }

@Suppress("ObjectPropertyName")
private var _Securityscorecard: ImageVector? = null

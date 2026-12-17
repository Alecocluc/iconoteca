package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Padlet: ImageVector
    get() {
        if (_Padlet != null) {
            return _Padlet!!
        }
        _Padlet = ImageVector.Builder(
            name = "Padlet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.2582f, 2.3987f)
                curveToRelative(-0.2791f, 0.0038f, -0.573f, 0.1774f, -0.6906f, 0.4496f)
                lineToRelative(-4.9783f, 11.566f)
                horizontalLineToRelative(0.001f)
                lineToRelative(1.7144f, 6.3107f)
                curveToRelative(0.1384f, 0.6059f, 0.7421f, 0.9857f, 1.3488f, 0.8481f)
                lineToRelative(2.6047f, -0.5912f)
                lineToRelative(-0.4004f, -5.013f)
                lineToRelative(0.0005f, -0.0009f)
                lineToRelative(-5.2671f, -1.5532f)
                lineToRelative(5.2666f, 0.753f)
                close()
                moveToRelative(0.001f, 0f)
                lineToRelative(0.3965f, 12.769f)
                lineToRelative(5.2714f, -0.7533f)
                lineToRelative(-4.9784f, -11.5661f)
                horizontalLineToRelative(0.0005f)
                curveToRelative(-0.1176f, -0.2722f, -0.411f, -0.4457f, -0.69f, -0.4496f)
                close()
                moveTo(0.4407f, 7.5341f)
                curveToRelative(-0.3107f, 0.0029f, -0.5609f, 0.35f, -0.3797f, 0.6662f)
                lineToRelative(5.7242f, 9.9861f)
                lineToRelative(-0.9681f, -3.562f)
                arcToRelative(0.7983f, 0.7983f, 0f, false, true, 0.037f, -0.526f)
                lineToRelative(1.4594f, -3.391f)
                lineTo(0.6612f, 7.5918f)
                arcToRelative(0.4446f, 0.4446f, 0f, false, false, -0.2204f, -0.0576f)
                close()
                moveToRelative(19.173f, 1.6802f)
                lineToRelative(-3.419f, 1.4758f)
                lineToRelative(1.4669f, 3.4083f)
                horizontalLineToRelative(0.001f)
                arcToRelative(0.7968f, 0.7968f, 0f, false, true, 0.037f, 0.5255f)
                lineToRelative(-0.924f, 3.4008f)
                lineToRelative(5.621f, -8.8104f)
                close()
                moveToRelative(2.7829f, 0f)
                lineToRelative(-0.669f, 2.4636f)
                lineToRelative(1.795f, 0.8528f)
                curveToRelative(0.2914f, 0.1384f, 0.5896f, -0.177f, 0.4351f, -0.46f)
                horizontalLineToRelative(-0.0005f)
                close()
                moveToRelative(-5.4696f, 5.2005f)
                lineToRelative(-5.2676f, 1.5541f)
                lineToRelative(-0.4004f, 5.013f)
                lineToRelative(2.6047f, 0.5912f)
                curveToRelative(0.6067f, 0.1376f, 1.2102f, -0.2422f, 1.3479f, -0.848f)
                close()
            }
        }.build()
        return _Padlet!!
    }

@Suppress("ObjectPropertyName")
private var _Padlet: ImageVector? = null

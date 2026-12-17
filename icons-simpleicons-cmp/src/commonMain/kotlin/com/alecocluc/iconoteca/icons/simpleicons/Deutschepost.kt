package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Deutschepost: ImageVector
    get() {
        if (_Deutschepost != null) {
            return _Deutschepost!!
        }
        _Deutschepost = ImageVector.Builder(
            name = "Deutschepost",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.057f, 18.221f)
                lineTo(7.839f, 21.47f)
                horizontalLineTo(4.652f)
                lineToRelative(3.219f, -3.249f)
                close()
                moveToRelative(-4.299f, 0f)
                lineTo(3.541f, 21.47f)
                horizontalLineTo(0.354f)
                lineToRelative(3.219f, -3.249f)
                close()
                moveToRelative(8.227f, 0f)
                lineToRelative(3.219f, 3.249f)
                horizontalLineToRelative(-3.187f)
                lineToRelative(-3.22f, -3.249f)
                close()
                moveToRelative(4.3f, 0f)
                lineToRelative(3.217f, 3.249f)
                horizontalLineToRelative(-3.187f)
                lineToRelative(-3.218f, -3.249f)
                close()
                moveTo(10.465f, 2.53f)
                curveToRelative(3.765f, -0.003f, 6.88f, 2.74f, 6.865f, 6.676f)
                curveToRelative(0.553f, -1.502f, 0.937f, -3.789f, 1.016f, -5.39f)
                lineTo(24f, 5.22f)
                curveToRelative(-0.452f, 6.621f, -5.43f, 12.42f, -12.815f, 12.416f)
                curveTo(2.832f, 17.635f, -0.397f, 10.389f, 0.039f, 4.899f)
                lineToRelative(2.453f, -0.779f)
                curveToRelative(-0.399f, 3.125f, 0.57f, 5.378f, 1.238f, 6.41f)
                curveToRelative(-0.795f, -4.42f, 2.549f, -7.998f, 6.735f, -8f)
                moveToRelative(0.011f, 2.301f)
                arcToRelative(4.519f, 4.519f, 0f, false, false, -4.524f, 4.514f)
                arcToRelative(4.519f, 4.519f, 0f, false, false, 4.524f, 4.514f)
                arcToRelative(4.518f, 4.518f, 0f, false, false, 4.525f, -4.514f)
                arcToRelative(4.518f, 4.518f, 0f, false, false, -4.525f, -4.514f)
            }
        }.build()
        return _Deutschepost!!
    }

@Suppress("ObjectPropertyName")
private var _Deutschepost: ImageVector? = null

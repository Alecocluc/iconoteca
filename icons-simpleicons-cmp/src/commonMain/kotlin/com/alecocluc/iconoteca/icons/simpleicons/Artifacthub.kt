package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Artifacthub: ImageVector
    get() {
        if (_Artifacthub != null) {
            return _Artifacthub!!
        }
        _Artifacthub = ImageVector.Builder(
            name = "Artifacthub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9999f, 24.00044f)
                curveToRelative(-0.617f, 0.0012f, -1.24209f, -0.17217f, -1.78008f, -0.50002f)
                lineToRelative(-7.50975f, -4.29263f)
                curveToRelative(-1.01763f, -0.61684f, -1.64001f, -1.71772f, -1.64066f, -2.9077f)
                verticalLineTo(7.72971f)
                curveToRelative(0f, -1.25305f, 0.63694f, -2.36948f, 1.76008f, -3.01013f)
                lineTo(10.25041f, 0.47895f)
                curveToRelative(1.08003f, -0.63867f, 2.41512f, -0.63767f, 3.49515f, 0.001f)
                lineToRelative(7.41975f, 4.23763f)
                curveToRelative(1.08007f, 0.59613f, 1.7714f, 1.7341f, 1.76266f, 3.01013f)
                verticalLineToRelative(8.58195f)
                curveToRelative(0f, 0.96773f, -0.44338f, 2.16388f, -1.63666f, 2.89856f)
                lineToRelative(-7.51074f, 4.2922f)
                curveToRelative(-0.56347f, 0.34395f, -1.19861f, 0.50002f, -1.78167f, 0.50002f)
                close()
                moveToRelative(-0.50002f, -21.34695f)
                lineTo(3.95513f, 6.96224f)
                curveToRelative(-0.2006f, 0.1567f, -0.37906f, 0.36914f, -0.37902f, 0.76747f)
                lineToRelative(0.001f, 8.67039f)
                curveToRelative(0.03753f, 0.22045f, 0.11891f, 0.42808f, 0.37302f, 0.63459f)
                lineToRelative(7.55975f, 4.31663f)
                curveToRelative(0.26601f, 0.172f, 0.66403f, 0.21f, 0.98504f, 0f)
                lineToRelative(7.51792f, -4.29663f)
                curveToRelative(0.23173f, -0.14844f, 0.37102f, -0.38858f, 0.41002f, -0.65359f)
                verticalLineTo(7.72971f)
                curveToRelative(0.0095f, -0.29884f, -0.13595f, -0.5886f, -0.37702f, -0.76547f)
                lineTo(12.49993f, 2.6525f)
                curveToRelative(-0.39058f, -0.23932f, -0.7592f, -0.15575f, -1.00004f, 0.001f)
                close()
            }
        }.build()
        return _Artifacthub!!
    }

@Suppress("ObjectPropertyName")
private var _Artifacthub: ImageVector? = null

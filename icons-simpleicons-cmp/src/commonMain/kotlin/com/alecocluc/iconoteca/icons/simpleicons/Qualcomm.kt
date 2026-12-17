package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qualcomm: ImageVector
    get() {
        if (_Qualcomm != null) {
            return _Qualcomm!!
        }
        _Qualcomm = ImageVector.Builder(
            name = "Qualcomm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(6.22933f, 0f, 1.5761f, 4.48645f, 1.5761f, 10.47394f)
                curveToRelative(0f, 6.00417f, 4.65323f, 10.47394f, 10.4239f, 10.47394f)
                curveToRelative(0.98402f, 0f, 1.93468f, -0.13343f, 2.8353f, -0.3836f)
                lineToRelative(1.13412f, 2.9187f)
                curveToRelative(0.11675f, 0.31688f, 0.35025f, 0.51702f, 0.7672f, 0.51702f)
                horizontalLineToRelative(1.80125f)
                curveToRelative(0.43364f, 0f, 0.75052f, -0.28353f, 0.55038f, -0.83391f)
                lineToRelative(-1.46768f, -3.81932f)
                curveToRelative(2.88534f, -1.81793f, 4.80333f, -5.03683f, 4.80333f, -8.8895f)
                curveTo(22.4239f, 4.48644f, 17.77067f, 0f, 12f, 0f)
                moveToRelative(4.53648f, 16.5615f)
                lineToRelative(-1.31758f, -3.41904f)
                curveToRelative(-0.11675f, -0.28353f, -0.35024f, -0.55038f, -0.85059f, -0.55038f)
                horizontalLineToRelative(-1.71786f)
                curveToRelative(-0.43363f, 0f, -0.7672f, 0.28353f, -0.56706f, 0.83391f)
                lineToRelative(1.73454f, 4.48645f)
                curveToRelative(-0.56706f, 0.1501f, -1.18416f, 0.21682f, -1.81793f, 0.21682f)
                curveToRelative(-4.2196f, 0f, -7.22168f, -3.31897f, -7.22168f, -7.65532f)
                curveTo(4.77832f, 6.1376f, 7.7804f, 2.81862f, 12f, 2.81862f)
                reflectiveCurveToRelative(7.22168f, 3.31898f, 7.22168f, 7.65532f)
                curveToRelative(0f, 2.5351f, -1.01737f, 4.70327f, -2.6852f, 6.08756f)
            }
        }.build()
        return _Qualcomm!!
    }

@Suppress("ObjectPropertyName")
private var _Qualcomm: ImageVector? = null

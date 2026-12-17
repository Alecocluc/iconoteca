package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sitecore: ImageVector
    get() {
        if (_Sitecore != null) {
            return _Sitecore!!
        }
        _Sitecore = ImageVector.Builder(
            name = "Sitecore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.37f, 0f, 0f, 5.37f, 0f, 12f)
                reflectiveCurveToRelative(5.37f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.37f, 12f, -12f)
                reflectiveCurveTo(18.63f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 3.266f)
                arcTo(8.714f, 8.714f, 0f, false, true, 20.734f, 12f)
                curveToRelative(0f, 4.815f, -3.92f, 8.734f, -8.734f, 8.734f)
                arcTo(8.73f, 8.73f, 0f, false, true, 3.266f, 12f)
                arcTo(8.73f, 8.73f, 0f, false, true, 12f, 3.266f)
                close()
                moveToRelative(6.701f, 3.847f)
                lineToRelative(-2.878f, 1.839f)
                curveToRelative(0.87f, 1.379f, 0.991f, 2.879f, 0.314f, 4.403f)
                curveToRelative(-0.774f, 1.838f, -2.613f, 3.41f, -4.694f, 4.16f)
                arcToRelative(7.337f, 7.337f, 0f, false, false, 2.662f, -0.87f)
                curveToRelative(2.032f, -1.137f, 3.194f, -3.073f, 3.29f, -5.468f)
                verticalLineToRelative(-0.218f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.168f, -1.427f, -0.725f, -2.734f, -1.524f, -3.846f)
                close()
                moveToRelative(-0.87f, 4.282f)
                curveToRelative(-0.17f, 2.42f, -1.428f, 4.476f, -3.508f, 5.613f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, -3.92f, 0.992f)
                arcToRelative(9.19f, 9.19f, 0f, false, true, -3.194f, -0.58f)
                curveToRelative(1.259f, 0.774f, 2.662f, 1.21f, 4.113f, 1.21f)
                horizontalLineToRelative(0.025f)
                curveToRelative(2.613f, 0f, 4.984f, -1.38f, 6.314f, -3.727f)
                lineToRelative(0.121f, -0.193f)
                lineToRelative(1.621f, 1.04f)
                arcTo(8.166f, 8.166f, 0f, false, false, 20.3f, 12f)
                curveToRelative(0f, -0.194f, -0.025f, -0.387f, -0.025f, -0.605f)
                close()
                moveToRelative(0.072f, 3.943f)
                curveToRelative(-1.427f, 2.323f, -3.846f, 3.726f, -6.556f, 3.726f)
                curveToRelative(-2.637f, 0f, -5.105f, -1.306f, -6.847f, -3.532f)
                curveToRelative(1.33f, 2.807f, 4.185f, 4.766f, 7.5f, 4.766f)
                arcToRelative(8.267f, 8.267f, 0f, false, false, 7.185f, -4.161f)
                close()
            }
        }.build()
        return _Sitecore!!
    }

@Suppress("ObjectPropertyName")
private var _Sitecore: ImageVector? = null

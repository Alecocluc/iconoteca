package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Filen: ImageVector
    get() {
        if (_Filen != null) {
            return _Filen!!
        }
        _Filen = ImageVector.Builder(
            name = "Filen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.387f, 0f, 0f, 5.387f, 0f, 12f)
                reflectiveCurveToRelative(5.387f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.387f, 12f, -12f)
                reflectiveCurveTo(18.613f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 1.531f)
                arcToRelative(10.47f, 10.47f, 0f, false, true, 6.384f, 2.196f)
                verticalLineToRelative(3.92f)
                horizontalLineTo(8.052f)
                arcToRelative(0.749f, 0.749f, 0f, false, false, -0.749f, 0.748f)
                verticalLineToRelative(2.373f)
                curveToRelative(-0.425f, 0.26f, -0.69f, 0.719f, -0.7f, 1.217f)
                arcTo(1.464f, 1.464f, 0f, true, false, 8.83f, 10.74f)
                verticalLineTo(9.172f)
                horizontalLineToRelative(10.332f)
                arcToRelative(0.749f, 0.749f, 0f, false, false, 0.748f, -0.75f)
                verticalLineTo(5.193f)
                arcTo(10.47f, 10.47f, 0f, false, true, 22.47f, 12f)
                lineToRelative(-0.012f, 0.151f)
                horizontalLineToRelative(-3.324f)
                arcToRelative(0.749f, 0.749f, 0f, false, false, -0.749f, 0.749f)
                verticalLineToRelative(7.372f)
                arcToRelative(10.47f, 10.47f, 0f, false, true, -1.963f, 1.193f)
                verticalLineTo(14.12f)
                curveToRelative(0.425f, -0.26f, 0.69f, -0.718f, 0.7f, -1.217f)
                arcToRelative(1.464f, 1.464f, 0f, false, false, -2.927f, 0f)
                curveToRelative(0.01f, 0.499f, 0.275f, 0.957f, 0.7f, 1.217f)
                verticalLineToRelative(7.92f)
                arcToRelative(10.47f, 10.47f, 0f, false, true, -2.894f, 0.43f)
                arcToRelative(10.463f, 10.463f, 0f, false, true, -3.19f, -0.502f)
                verticalLineToRelative(-6.024f)
                horizontalLineToRelative(1.83f)
                curveToRelative(0.259f, 0.426f, 0.718f, 0.69f, 1.216f, 0.7f)
                arcToRelative(1.464f, 1.464f, 0f, false, false, 0f, -2.927f)
                arcToRelative(1.464f, 1.464f, 0f, false, false, -1.217f, 0.7f)
                horizontalLineTo(8.033f)
                arcToRelative(0.749f, 0.749f, 0f, false, false, -0.749f, 0.75f)
                verticalLineToRelative(6.177f)
                arcTo(10.471f, 10.471f, 0f, false, true, 4.8f, 19.576f)
                verticalLineTo(5.252f)
                horizontalLineToRelative(8.314f)
                curveToRelative(0.26f, 0.425f, 0.718f, 0.69f, 1.216f, 0.7f)
                arcToRelative(1.464f, 1.464f, 0f, false, false, 0f, -2.928f)
                arcToRelative(1.464f, 1.464f, 0f, false, false, -1.216f, 0.701f)
                horizontalLineTo(5.619f)
                arcTo(10.47f, 10.47f, 0f, false, true, 12f, 1.532f)
                close()
                moveTo(3.274f, 6.266f)
                verticalLineToRelative(11.468f)
                arcTo(10.469f, 10.469f, 0f, false, true, 1.53f, 12f)
                curveToRelative(0.01f, -2.04f, 0.615f, -4.033f, 1.743f, -5.734f)
                close()
                moveToRelative(16.637f, 7.412f)
                horizontalLineToRelative(2.42f)
                arcToRelative(10.47f, 10.47f, 0f, false, true, -2.42f, 5.13f)
                close()
            }
        }.build()
        return _Filen!!
    }

@Suppress("ObjectPropertyName")
private var _Filen: ImageVector? = null

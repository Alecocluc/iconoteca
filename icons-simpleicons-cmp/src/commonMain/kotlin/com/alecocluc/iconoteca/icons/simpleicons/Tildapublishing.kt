package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tildapublishing: ImageVector
    get() {
        if (_Tildapublishing != null) {
            return _Tildapublishing!!
        }
        _Tildapublishing = ImageVector.Builder(
            name = "Tildapublishing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.384f, 0f, 0f, 5.384f, 0f, 12f)
                reflectiveCurveToRelative(5.384f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.384f, 12f, -12f)
                reflectiveCurveTo(18.616f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 0.775f)
                curveTo(18.192f, 0.775f, 23.225f, 5.808f, 23.225f, 12f)
                curveToRelative(0f, 6.192f, -5.033f, 11.225f, -11.225f, 11.225f)
                curveTo(5.808f, 23.225f, 0.775f, 18.192f, 0.775f, 12f)
                curveTo(0.775f, 5.808f, 5.808f, 0.775f, 12f, 0.775f)
                close()
                moveTo(8.904f, 6.584f)
                curveToRelative(-1.36f, 0f, -2.52f, 1.16f, -2.52f, 3.287f)
                lineToRelative(1.352f, 0.193f)
                curveToRelative(0.192f, -1.352f, 0.576f, -1.935f, 1.352f, -1.935f)
                curveToRelative(0.776f, 0f, 1.167f, 0.19f, 2.52f, 0.967f)
                curveToRelative(1.351f, 0.776f, 1.735f, 0.968f, 3.095f, 0.968f)
                reflectiveCurveToRelative(2.714f, -0.969f, 2.522f, -3.289f)
                horizontalLineTo(15.87f)
                curveToRelative(0f, 1.16f, -0.382f, 1.745f, -1.158f, 1.745f)
                curveToRelative(-0.776f, 0f, -1.169f, -0.191f, -2.713f, -0.967f)
                reflectiveCurveToRelative(-1.736f, -0.969f, -3.096f, -0.969f)
                close()
                moveToRelative(2.127f, 3.48f)
                verticalLineToRelative(8.905f)
                horizontalLineToRelative(1.553f)
                verticalLineToRelative(-8.32f)
                lineToRelative(-1.553f, -0.585f)
                close()
            }
        }.build()
        return _Tildapublishing!!
    }

@Suppress("ObjectPropertyName")
private var _Tildapublishing: ImageVector? = null

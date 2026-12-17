package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Snowmobile: ImageVector
    get() {
        if (_Snowmobile != null) {
            return _Snowmobile!!
        }
        _Snowmobile = ImageVector.Builder(
            name = "Snowmobile",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 14f)
                horizontalLineToRelative(-6.7f)
                lineToRelative(-7.45f, -2.23f)
                lineToRelative(0.31f, -0.62f)
                lineToRelative(8.44f, 0.85f)
                lineToRelative(3.93f, -2.94f)
                reflectiveCurveToRelative(3.77f, 3.44f, 4.27f, 4.14f)
                curveToRelative(0f, 0f, -1.1f, 0.8f, -2.8f, 0.8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 17f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-0.17f)
                lineToRelative(-2.2f, -2.2f)
                curveTo(20.58f, 15.37f, 22f, 14.4f, 22f, 13f)
                curveToRelative(0f, -1f, -8f, -8f, -8f, -8f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.25f)
                lineToRelative(0.8f, 0.72f)
                lineTo(11f, 10f)
                lineTo(2f, 9f)
                lineToRelative(-2f, 4f)
                lineToRelative(4.54f, 1.36f)
                lineToRelative(-3.49f, 1.88f)
                curveTo(-0.77f, 17.22f, -0.07f, 20f, 2f, 20f)
                horizontalLineToRelative(6f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                horizontalLineToRelative(4f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(8f, 18f)
                horizontalLineTo(2f)
                lineToRelative(5.25f, -2.83f)
                lineTo(10f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveToRelative(9f, -4f)
                horizontalLineToRelative(-6.7f)
                lineToRelative(-7.45f, -2.23f)
                lineToRelative(0.31f, -0.62f)
                lineToRelative(8.44f, 0.85f)
                lineToRelative(3.93f, -2.94f)
                reflectiveCurveToRelative(3.77f, 3.44f, 4.27f, 4.14f)
                curveToRelative(0f, 0f, -1.1f, 0.8f, -2.8f, 0.8f)
                close()
            }
        }.build()
        return _Snowmobile!!
    }

@Suppress("ObjectPropertyName")
private var _Snowmobile: ImageVector? = null

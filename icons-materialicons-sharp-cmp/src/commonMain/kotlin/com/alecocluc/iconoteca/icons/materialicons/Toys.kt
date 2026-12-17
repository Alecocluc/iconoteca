package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Toys: ImageVector
    get() {
        if (_Toys != null) {
            return _Toys!!
        }
        _Toys = ImageVector.Builder(
            name = "Toys",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.72f, 10f)
                lineToRelative(-2f, -6f)
                horizontalLineTo(7.28f)
                lineTo(5.81f, 8.4f)
                lineTo(4.41f, 7f)
                lineToRelative(1f, -1f)
                lineTo(4f, 4.59f)
                lineTo(0.59f, 8f)
                lineTo(2f, 9.41f)
                lineToRelative(1f, -1f)
                lineTo(4.59f, 10f)
                horizontalLineTo(2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2.18f)
                arcTo(3f, 3f, 0f, false, false, 7f, 20f)
                curveToRelative(1.3f, 0f, 2.4f, -0.84f, 2.82f, -2f)
                horizontalLineToRelative(4.37f)
                curveToRelative(0.41f, 1.16f, 1.51f, 2f, 2.82f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, 2.82f, -2f)
                horizontalLineTo(22f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-3.28f)
                close()
                moveTo(7f, 18f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(4f, -8f)
                horizontalLineTo(7.41f)
                lineToRelative(-0.02f, -0.02f)
                lineTo(8.72f, 6f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(2f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.28f)
                lineToRelative(1.33f, 4f)
                horizontalLineTo(13f)
                close()
                moveToRelative(4f, 8f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _Toys!!
    }

@Suppress("ObjectPropertyName")
private var _Toys: ImageVector? = null

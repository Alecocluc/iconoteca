package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.EuroSymbol: ImageVector
    get() {
        if (_EuroSymbol != null) {
            return _EuroSymbol!!
        }
        _EuroSymbol = ImageVector.Builder(
            name = "EuroSymbol",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 18.5f)
                arcTo(6.48f, 6.48f, 0f, false, true, 9.24f, 15f)
                horizontalLineTo(15f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8.58f)
                curveToRelative(-0.05f, -0.33f, -0.08f, -0.66f, -0.08f, -1f)
                reflectiveCurveToRelative(0.03f, -0.67f, 0.08f, -1f)
                horizontalLineTo(15f)
                verticalLineTo(9f)
                horizontalLineTo(9.24f)
                arcTo(6.491f, 6.491f, 0f, false, true, 15f, 5.5f)
                curveToRelative(1.61f, 0f, 3.09f, 0.59f, 4.23f, 1.57f)
                lineTo(21f, 5.3f)
                arcTo(8.955f, 8.955f, 0f, false, false, 15f, 3f)
                curveToRelative(-3.92f, 0f, -7.24f, 2.51f, -8.48f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.06f)
                arcToRelative(8.262f, 8.262f, 0f, false, false, 0f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.52f)
                curveToRelative(1.24f, 3.49f, 4.56f, 6f, 8.48f, 6f)
                curveToRelative(2.31f, 0f, 4.41f, -0.87f, 6f, -2.3f)
                lineToRelative(-1.78f, -1.77f)
                curveToRelative(-1.13f, 0.98f, -2.6f, 1.57f, -4.22f, 1.57f)
                close()
            }
        }.build()
        return _EuroSymbol!!
    }

@Suppress("ObjectPropertyName")
private var _EuroSymbol: ImageVector? = null

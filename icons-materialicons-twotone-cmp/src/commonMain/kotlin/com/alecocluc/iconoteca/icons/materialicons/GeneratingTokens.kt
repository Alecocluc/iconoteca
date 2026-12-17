package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.GeneratingTokens: ImageVector
    get() {
        if (_GeneratingTokens != null) {
            return _GeneratingTokens!!
        }
        _GeneratingTokens = ImageVector.Builder(
            name = "GeneratingTokens",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 6f)
                curveToRelative(-3.31f, 0f, -6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(3f, 4.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                reflectiveCurveToRelative(-3.58f, -8f, -8f, -8f)
                close()
                moveToRelative(0f, 14f)
                curveToRelative(-3.31f, 0f, -6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                reflectiveCurveToRelative(6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                close()
                moveToRelative(3f, -7.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(8.25f, -6.75f)
                lineTo(23f, 5f)
                lineToRelative(-2.75f, 1.25f)
                lineTo(19f, 9f)
                lineToRelative(-1.25f, -2.75f)
                lineTo(15f, 5f)
                lineToRelative(2.75f, -1.25f)
                lineTo(19f, 1f)
                lineToRelative(1.25f, 2.75f)
                close()
                moveToRelative(0f, 14f)
                lineTo(23f, 19f)
                lineToRelative(-2.75f, 1.25f)
                lineTo(19f, 23f)
                lineToRelative(-1.25f, -2.75f)
                lineTo(15f, 19f)
                lineToRelative(2.75f, -1.25f)
                lineTo(19f, 15f)
                lineToRelative(1.25f, 2.75f)
                close()
            }
        }.build()
        return _GeneratingTokens!!
    }

@Suppress("ObjectPropertyName")
private var _GeneratingTokens: ImageVector? = null

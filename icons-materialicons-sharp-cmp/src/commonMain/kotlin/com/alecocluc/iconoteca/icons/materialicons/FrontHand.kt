package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FrontHand: ImageVector
    get() {
        if (_FrontHand != null) {
            return _FrontHand!!
        }
        _FrontHand = ImageVector.Builder(
            name = "FrontHand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 8f)
                verticalLineToRelative(7f)
                horizontalLineTo(18f)
                curveToRelative(-1.65f, 0f, -3f, 1.35f, -3f, 3f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, -2.04f, 1.53f, -3.72f, 3.5f, -3.97f)
                verticalLineTo(2f)
                horizontalLineTo(15f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-1f)
                verticalLineTo(0f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(-1f)
                verticalLineTo(1.5f)
                horizontalLineTo(8f)
                verticalLineTo(12f)
                horizontalLineTo(7f)
                verticalLineTo(4.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(11.25f)
                curveToRelative(0f, 4.56f, 3.69f, 8.25f, 8.25f, 8.25f)
                reflectiveCurveTo(21f, 20.31f, 21f, 15.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _FrontHand!!
    }

@Suppress("ObjectPropertyName")
private var _FrontHand: ImageVector? = null

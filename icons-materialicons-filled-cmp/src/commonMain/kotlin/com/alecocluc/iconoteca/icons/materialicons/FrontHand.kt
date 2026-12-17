package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FrontHand: ImageVector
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
                moveTo(19.75f, 8f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(15f)
                horizontalLineTo(18f)
                curveToRelative(-1.65f, 0f, -3f, 1.35f, -3f, 3f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, -2.04f, 1.53f, -3.72f, 3.5f, -3.97f)
                verticalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1f)
                verticalLineTo(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1f)
                verticalLineTo(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(7f)
                verticalLineTo(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 4.56f, 3.69f, 8.25f, 8.25f, 8.25f)
                reflectiveCurveTo(21f, 20.31f, 21f, 15.75f)
                verticalLineToRelative(-6.5f)
                curveTo(21f, 8.56f, 20.44f, 8f, 19.75f, 8f)
                close()
            }
        }.build()
        return _FrontHand!!
    }

@Suppress("ObjectPropertyName")
private var _FrontHand: ImageVector? = null

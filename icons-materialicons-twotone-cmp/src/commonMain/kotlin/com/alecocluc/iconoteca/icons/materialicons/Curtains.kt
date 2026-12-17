package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Curtains: ImageVector
    get() {
        if (_Curtains != null) {
            return _Curtains!!
        }
        _Curtains = ImageVector.Builder(
            name = "Curtains",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 13.14f)
                verticalLineTo(19f)
                horizontalLineToRelative(3.94f)
                curveToRelative(-0.3f, -2.93f, -1.89f, -5.27f, -3.94f, -5.86f)
                close()
                moveTo(9.94f, 5f)
                horizontalLineTo(6f)
                verticalLineToRelative(5.86f)
                curveTo(8.05f, 10.27f, 9.64f, 7.93f, 9.94f, 5f)
                close()
                moveToRelative(4.12f, 14f)
                horizontalLineTo(18f)
                verticalLineToRelative(-5.86f)
                curveToRelative(-2.05f, 0.59f, -3.64f, 2.93f, -3.94f, 5.86f)
                close()
                moveTo(18f, 10.86f)
                verticalLineTo(5f)
                horizontalLineToRelative(-3.94f)
                curveToRelative(0.3f, 2.93f, 1.89f, 5.27f, 3.94f, 5.86f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(6f, 5f)
                horizontalLineToRelative(3.94f)
                curveToRelative(-0.3f, 2.93f, -1.89f, 5.27f, -3.94f, 5.86f)
                verticalLineTo(5f)
                close()
                moveToRelative(0f, 14f)
                verticalLineToRelative(-5.86f)
                curveToRelative(2.05f, 0.58f, 3.64f, 2.93f, 3.94f, 5.86f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5.95f, 0f)
                curveToRelative(-0.26f, -3.06f, -1.72f, -5.65f, -3.76f, -7f)
                curveToRelative(2.04f, -1.35f, 3.5f, -3.94f, 3.76f, -7f)
                horizontalLineToRelative(0.09f)
                curveToRelative(0.26f, 3.06f, 1.72f, 5.65f, 3.76f, 7f)
                curveToRelative(-2.04f, 1.35f, -3.5f, 3.94f, -3.76f, 7f)
                horizontalLineToRelative(-0.09f)
                close()
                moveTo(18f, 19f)
                horizontalLineToRelative(-3.94f)
                curveToRelative(0.3f, -2.93f, 1.89f, -5.27f, 3.94f, -5.86f)
                verticalLineTo(19f)
                close()
                moveToRelative(0f, -8.14f)
                curveToRelative(-2.05f, -0.58f, -3.64f, -2.93f, -3.94f, -5.86f)
                horizontalLineTo(18f)
                verticalLineToRelative(5.86f)
                close()
            }
        }.build()
        return _Curtains!!
    }

@Suppress("ObjectPropertyName")
private var _Curtains: ImageVector? = null

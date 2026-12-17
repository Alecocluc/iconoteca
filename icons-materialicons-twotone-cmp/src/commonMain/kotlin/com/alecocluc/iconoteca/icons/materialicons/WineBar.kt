package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.WineBar: ImageVector
    get() {
        if (_WineBar != null) {
            return _WineBar!!
        }
        _WineBar = ImageVector.Builder(
            name = "WineBar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 13f)
                curveToRelative(-1.86f, 0f, -3.41f, -1.28f, -3.86f, -3f)
                horizontalLineToRelative(7.72f)
                curveToRelative(-0.45f, 1.72f, -2f, 3f, -3.86f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 2.97f, 2.16f, 5.43f, 5f, 5.91f)
                verticalLineTo(19f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-4.09f)
                curveToRelative(2.84f, -0.48f, 5f, -2.94f, 5f, -5.91f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(6f, 10f)
                curveToRelative(-1.86f, 0f, -3.41f, -1.28f, -3.86f, -3f)
                horizontalLineToRelative(7.72f)
                curveToRelative(-0.45f, 1.72f, -2f, 3f, -3.86f, 3f)
                close()
                moveToRelative(4f, -5f)
                horizontalLineTo(8f)
                verticalLineTo(5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _WineBar!!
    }

@Suppress("ObjectPropertyName")
private var _WineBar: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NoFood: ImageVector
    get() {
        if (_NoFood != null) {
            return _NoFood!!
        }
        _NoFood = ImageVector.Builder(
            name = "NoFood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8.16f, 11f)
                curveToRelative(-1.43f, 0.07f, -3.52f, 0.57f, -4.54f, 2f)
                horizontalLineToRelative(6.55f)
                lineToRelative(-2.01f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 21f)
                horizontalLineToRelative(15.01f)
                verticalLineToRelative(0.98f)
                curveToRelative(0f, 0.56f, -0.45f, 1.01f, -1.01f, 1.01f)
                horizontalLineTo(2.01f)
                curveToRelative(-0.56f, 0f, -1.01f, -0.45f, -1.01f, -1.01f)
                verticalLineTo(21f)
                close()
                moveToRelative(19.49f, 2.31f)
                lineTo(16f, 18.83f)
                verticalLineTo(19f)
                horizontalLineTo(1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(1f)
                curveToRelative(0f, -3.24f, 2.46f, -5.17f, 5.38f, -5.79f)
                lineToRelative(-5.7f, -5.7f)
                lineTo(2.1f, 2.1f)
                lineTo(13f, 13f)
                lineToRelative(2f, 2f)
                lineToRelative(6.9f, 6.9f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(10.17f, 13f)
                lineToRelative(-2f, -2f)
                curveToRelative(-1.42f, 0.06f, -3.52f, 0.56f, -4.55f, 2f)
                horizontalLineToRelative(6.55f)
                close()
                moveTo(23f, 5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-5f)
                lineToRelative(0.23f, 2f)
                horizontalLineToRelative(9.56f)
                lineToRelative(-1f, 9.97f)
                lineToRelative(1.83f, 1.83f)
                lineTo(23f, 5f)
                close()
            }
        }.build()
        return _NoFood!!
    }

@Suppress("ObjectPropertyName")
private var _NoFood: ImageVector? = null

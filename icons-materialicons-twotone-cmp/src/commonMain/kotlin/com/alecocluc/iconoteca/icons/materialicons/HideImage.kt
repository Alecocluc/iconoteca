package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HideImage: ImageVector
    get() {
        if (_HideImage != null) {
            return _HideImage!!
        }
        _HideImage = ImageVector.Builder(
            name = "HideImage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(16.17f, 19f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(6f)
                lineToRelative(3f, -4f)
                lineToRelative(2.25f, 3f)
                lineToRelative(0.82f, -1.1f)
                lineTo(5f, 7.83f)
                verticalLineTo(19f)
                close()
                moveTo(7.83f, 5f)
                lineTo(19f, 16.17f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5f)
                verticalLineToRelative(11.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5.83f)
                lineToRelative(2f, 2f)
                horizontalLineTo(19f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(3f, 5.83f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(1.61f, 1.61f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(5f, 19f)
                verticalLineTo(7.83f)
                lineToRelative(7.07f, 7.07f)
                lineToRelative(-0.82f, 1.1f)
                lineTo(9f, 13f)
                lineToRelative(-3f, 4f)
                horizontalLineToRelative(8.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _HideImage!!
    }

@Suppress("ObjectPropertyName")
private var _HideImage: ImageVector? = null

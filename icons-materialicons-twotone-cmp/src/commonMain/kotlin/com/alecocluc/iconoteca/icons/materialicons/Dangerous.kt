package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Dangerous: ImageVector
    get() {
        if (_Dangerous != null) {
            return _Dangerous!!
        }
        _Dangerous = ImageVector.Builder(
            name = "Dangerous",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.1f, 5f)
                lineTo(5f, 9.1f)
                verticalLineToRelative(5.8f)
                lineTo(9.1f, 19f)
                horizontalLineToRelative(5.8f)
                lineToRelative(4.1f, -4.1f)
                verticalLineTo(9.1f)
                lineTo(14.9f, 5f)
                horizontalLineTo(9.1f)
                close()
                moveToRelative(7.14f, 9.83f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(12f, 13.41f)
                lineToRelative(-2.83f, 2.83f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(10.59f, 12f)
                lineTo(7.76f, 9.17f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12f, 10.59f)
                lineToRelative(2.83f, -2.83f)
                lineToRelative(1.41f, 1.41f)
                lineTo(13.41f, 12f)
                lineToRelative(2.83f, 2.83f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.73f, 3f)
                horizontalLineTo(8.27f)
                lineTo(3f, 8.27f)
                verticalLineToRelative(7.46f)
                lineTo(8.27f, 21f)
                horizontalLineToRelative(7.46f)
                lineTo(21f, 15.73f)
                verticalLineTo(8.27f)
                lineTo(15.73f, 3f)
                close()
                moveTo(19f, 14.9f)
                lineTo(14.9f, 19f)
                horizontalLineTo(9.1f)
                lineTo(5f, 14.9f)
                verticalLineTo(9.1f)
                lineTo(9.1f, 5f)
                horizontalLineToRelative(5.8f)
                lineTo(19f, 9.1f)
                verticalLineToRelative(5.8f)
                close()
                moveToRelative(-4.17f, -7.14f)
                lineTo(12f, 10.59f)
                lineTo(9.17f, 7.76f)
                lineTo(7.76f, 9.17f)
                lineTo(10.59f, 12f)
                lineToRelative(-2.83f, 2.83f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12f, 13.41f)
                lineToRelative(2.83f, 2.83f)
                lineToRelative(1.41f, -1.41f)
                lineTo(13.41f, 12f)
                lineToRelative(2.83f, -2.83f)
                lineToRelative(-1.41f, -1.41f)
                close()
            }
        }.build()
        return _Dangerous!!
    }

@Suppress("ObjectPropertyName")
private var _Dangerous: ImageVector? = null

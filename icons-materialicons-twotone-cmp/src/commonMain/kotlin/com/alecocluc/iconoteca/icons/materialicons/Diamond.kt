package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8.88f, 5f)
                horizontalLineTo(6.24f)
                lineToRelative(-1.5f, 3f)
                horizontalLineToRelative(2.64f)
                close()
                moveToRelative(10.38f, 3f)
                lineToRelative(-1.5f, -3f)
                horizontalLineToRelative(-2.64f)
                lineToRelative(1.5f, 3f)
                close()
                moveTo(11f, 16.68f)
                verticalLineTo(10f)
                horizontalLineTo(5.44f)
                close()
                moveToRelative(2f, 0f)
                lineTo(18.56f, 10f)
                horizontalLineTo(13f)
                close()
                moveTo(12.88f, 5f)
                horizontalLineToRelative(-1.76f)
                lineToRelative(-1.5f, 3f)
                horizontalLineToRelative(4.76f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                lineTo(2f, 9f)
                lineToRelative(10f, 12f)
                lineTo(22f, 9f)
                lineToRelative(-3f, -6f)
                close()
                moveToRelative(-1.24f, 2f)
                lineToRelative(1.5f, 3f)
                horizontalLineToRelative(-2.65f)
                lineToRelative(-1.5f, -3f)
                horizontalLineToRelative(2.65f)
                close()
                moveTo(6.24f, 5f)
                horizontalLineToRelative(2.65f)
                lineToRelative(-1.5f, 3f)
                horizontalLineTo(4.74f)
                lineToRelative(1.5f, -3f)
                close()
                moveTo(11f, 16.68f)
                lineTo(5.44f, 10f)
                horizontalLineTo(11f)
                verticalLineToRelative(6.68f)
                close()
                moveTo(9.62f, 8f)
                lineToRelative(1.5f, -3f)
                horizontalLineToRelative(1.76f)
                lineToRelative(1.5f, 3f)
                horizontalLineTo(9.62f)
                close()
                moveTo(13f, 16.68f)
                verticalLineTo(10f)
                horizontalLineToRelative(5.56f)
                lineTo(13f, 16.68f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null

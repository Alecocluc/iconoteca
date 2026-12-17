package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MoveDown: ImageVector
    get() {
        if (_MoveDown != null) {
            return _MoveDown!!
        }
        _MoveDown = ImageVector.Builder(
            name = "MoveDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15f, 6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 11f)
                curveToRelative(0f, 2.45f, 1.76f, 4.47f, 4.08f, 4.91f)
                lineToRelative(-1.49f, -1.49f)
                lineTo(7f, 13f)
                lineToRelative(4f, 4.01f)
                lineTo(7f, 21f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(1.58f, -1.58f)
                verticalLineToRelative(-0.06f)
                arcTo(7.007f, 7.007f, 0f, false, true, 1f, 11f)
                curveToRelative(0f, -3.87f, 3.13f, -7f, 7f, -7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                close()
                moveToRelative(19f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-2f, -2f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-7f, 4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _MoveDown!!
    }

@Suppress("ObjectPropertyName")
private var _MoveDown: ImageVector? = null

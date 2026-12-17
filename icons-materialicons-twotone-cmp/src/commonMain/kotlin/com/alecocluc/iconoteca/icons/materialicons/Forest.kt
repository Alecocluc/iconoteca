package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Forest: ImageVector
    get() {
        if (_Forest != null) {
            return _Forest!!
        }
        _Forest = ImageVector.Builder(
            name = "Forest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.48f, 10f)
                horizontalLineToRelative(1.68f)
                lineTo(15f, 5.49f)
                lineToRelative(-1.78f, 2.54f)
                lineTo(16f, 12f)
                horizontalLineToRelative(-1.86f)
                lineToRelative(2.57f, 4f)
                horizontalLineToRelative(3.63f)
                close()
                moveToRelative(-4.32f, 0f)
                lineTo(9f, 5.49f)
                lineTo(5.84f, 10f)
                horizontalLineToRelative(1.68f)
                lineToRelative(-3.86f, 6f)
                horizontalLineToRelative(10.68f)
                lineToRelative(-3.86f, -6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.14f, 12f)
                horizontalLineTo(22f)
                lineTo(15f, 2f)
                lineToRelative(-3f, 4.29f)
                lineTo(9f, 2f)
                lineTo(2f, 12f)
                horizontalLineToRelative(1.86f)
                lineTo(0f, 18f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(7f)
                lineToRelative(-3.86f, -6f)
                close()
                moveTo(3.66f, 16f)
                lineToRelative(3.86f, -6f)
                horizontalLineTo(5.84f)
                lineTo(9f, 5.49f)
                lineTo(12.16f, 10f)
                horizontalLineToRelative(-1.68f)
                lineToRelative(3.86f, 6f)
                horizontalLineTo(3.66f)
                close()
                moveToRelative(13.05f, 0f)
                lineToRelative(-2.57f, -4f)
                horizontalLineTo(16f)
                lineToRelative(-2.78f, -3.97f)
                lineTo(15f, 5.49f)
                lineTo(18.16f, 10f)
                horizontalLineToRelative(-1.68f)
                lineToRelative(3.86f, 6f)
                horizontalLineToRelative(-3.63f)
                close()
            }
        }.build()
        return _Forest!!
    }

@Suppress("ObjectPropertyName")
private var _Forest: ImageVector? = null

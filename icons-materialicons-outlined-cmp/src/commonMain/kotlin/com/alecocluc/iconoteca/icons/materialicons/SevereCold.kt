package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SevereCold: ImageVector
    get() {
        if (_SevereCold != null) {
            return _SevereCold!!
        }
        _SevereCold = ImageVector.Builder(
            name = "SevereCold",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 10.41f)
                lineToRelative(4f, -4f)
                lineTo(14.59f, 5f)
                lineTo(12f, 7.59f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3.59f)
                lineTo(7.41f, 5f)
                lineTo(6f, 6.41f)
                lineToRelative(4f, 4f)
                verticalLineTo(12f)
                horizontalLineTo(8.41f)
                lineToRelative(-4f, -4f)
                lineTo(3f, 9.41f)
                lineTo(5.59f, 12f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.59f)
                lineTo(3f, 16.59f)
                lineTo(4.41f, 18f)
                lineToRelative(4f, -4f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.59f)
                lineToRelative(-4f, 4f)
                lineTo(7.41f, 21f)
                lineTo(10f, 18.41f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3.59f)
                lineTo(14.59f, 21f)
                lineTo(16f, 19.59f)
                lineToRelative(-4f, -4f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.59f)
                lineToRelative(4f, 4f)
                lineTo(19f, 16.59f)
                lineTo(16.41f, 14f)
                horizontalLineTo(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(19f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _SevereCold!!
    }

@Suppress("ObjectPropertyName")
private var _SevereCold: ImageVector? = null

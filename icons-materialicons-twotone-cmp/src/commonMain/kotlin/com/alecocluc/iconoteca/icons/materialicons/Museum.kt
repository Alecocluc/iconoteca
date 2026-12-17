package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Museum: ImageVector
    get() {
        if (_Museum != null) {
            return _Museum!!
        }
        _Museum = ImageVector.Builder(
            name = "Museum",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 20f)
                horizontalLineToRelative(12f)
                verticalLineTo(9f)
                horizontalLineTo(6f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(2f, -9f)
                horizontalLineToRelative(2f)
                lineToRelative(2f, 3f)
                lineToRelative(2f, -3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                lineToRelative(-2f, 3f)
                lineToRelative(-2f, -3f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 11f)
                verticalLineTo(9f)
                lineTo(12f, 2f)
                lineTo(2f, 9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(9f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-4f, 9f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10f, 14f)
                lineToRelative(2f, 3f)
                lineToRelative(2f, -3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(-2f)
                lineToRelative(-2f, 3f)
                lineToRelative(-2f, -3f)
                horizontalLineTo(8f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _Museum!!
    }

@Suppress("ObjectPropertyName")
private var _Museum: ImageVector? = null

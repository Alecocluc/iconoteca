package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AccountBalance: ImageVector
    get() {
        if (_AccountBalance != null) {
            return _AccountBalance!!
        }
        _AccountBalance = ImageVector.Builder(
            name = "AccountBalance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(8.5f, 9f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(19f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-2.5f, -9f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(-7f, -6.74f)
                lineTo(16.71f, 6f)
                horizontalLineTo(6.29f)
                lineToRelative(5.21f, -2.74f)
                moveToRelative(0f, -2.26f)
                lineTo(2f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(19f)
                verticalLineTo(6f)
                lineToRelative(-9.5f, -5f)
                close()
            }
        }.build()
        return _AccountBalance!!
    }

@Suppress("ObjectPropertyName")
private var _AccountBalance: ImageVector? = null

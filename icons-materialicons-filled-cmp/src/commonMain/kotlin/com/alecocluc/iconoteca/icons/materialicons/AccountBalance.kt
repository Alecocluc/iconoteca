package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AccountBalance: ImageVector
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
                moveTo(4f, 10f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(2f, 19f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(3f)
                horizontalLineTo(2f)
                close()
                moveToRelative(15f, -9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-5f, -9f)
                lineTo(2f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _AccountBalance!!
    }

@Suppress("ObjectPropertyName")
private var _AccountBalance: ImageVector? = null

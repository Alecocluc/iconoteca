package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CardMembership: ImageVector
    get() {
        if (_CardMembership != null) {
            return _CardMembership!!
        }
        _CardMembership = ImageVector.Builder(
            name = "CardMembership",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                lineToRelative(4f, -2f)
                lineToRelative(4f, 2f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6f)
                verticalLineTo(2f)
                close()
                moveToRelative(-2f, 13f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _CardMembership!!
    }

@Suppress("ObjectPropertyName")
private var _CardMembership: ImageVector? = null

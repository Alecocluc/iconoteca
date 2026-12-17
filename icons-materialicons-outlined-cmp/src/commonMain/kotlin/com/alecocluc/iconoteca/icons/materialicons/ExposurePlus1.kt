package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ExposurePlus1: ImageVector
    get() {
        if (_ExposurePlus1 != null) {
            return _ExposurePlus1!!
        }
        _ExposurePlus1 = ImageVector.Builder(
            name = "ExposurePlus1",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 7f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(7f)
                close()
                moveToRelative(10f, 11f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7.38f)
                lineTo(15f, 8.4f)
                verticalLineTo(6.7f)
                lineTo(19.7f, 5f)
                horizontalLineToRelative(0.3f)
                verticalLineToRelative(13f)
                close()
            }
        }.build()
        return _ExposurePlus1!!
    }

@Suppress("ObjectPropertyName")
private var _ExposurePlus1: ImageVector? = null

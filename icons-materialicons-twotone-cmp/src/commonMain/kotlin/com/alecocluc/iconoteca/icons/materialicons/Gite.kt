package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Gite: ImageVector
    get() {
        if (_Gite != null) {
            return _Gite!!
        }
        _Gite = ImageVector.Builder(
            name = "Gite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 12f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(16f, 5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6.17f)
                lineToRelative(2f, -2f)
                lineToRelative(2f, 2f)
                verticalLineTo(17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6f)
                horizontalLineTo(9f)
                verticalLineTo(4f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                lineToRelative(-4f, 4f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-9f)
                lineToRelative(-4f, -4f)
                close()
                moveTo(4f, 12f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(16f, 5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6.17f)
                lineToRelative(2f, -2f)
                lineToRelative(2f, 2f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _Gite!!
    }

@Suppress("ObjectPropertyName")
private var _Gite: ImageVector? = null

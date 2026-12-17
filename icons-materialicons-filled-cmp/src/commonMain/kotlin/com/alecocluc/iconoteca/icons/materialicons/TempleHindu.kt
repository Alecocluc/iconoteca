package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TempleHindu: ImageVector
    get() {
        if (_TempleHindu != null) {
            return _TempleHindu!!
        }
        _TempleHindu = ImageVector.Builder(
            name = "TempleHindu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.6f, 11f)
                horizontalLineToRelative(10.8f)
                lineToRelative(-0.9f, -3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(20f, 11f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(2f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(8f)
                verticalLineTo(11f)
                close()
                moveToRelative(-4.1f, -5f)
                lineTo(15f, 3f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2.03f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.12f)
                lineTo(8.1f, 6f)
                close()
            }
        }.build()
        return _TempleHindu!!
    }

@Suppress("ObjectPropertyName")
private var _TempleHindu: ImageVector? = null

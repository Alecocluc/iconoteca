package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TempleHindu: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(13.51f, 5f)
                horizontalLineToRelative(-3.02f)
                lineToRelative(-0.6f, 2f)
                horizontalLineToRelative(4.22f)
                close()
                moveToRelative(1.2f, 4f)
                horizontalLineTo(9.29f)
                lineToRelative(-0.6f, 2f)
                horizontalLineToRelative(6.62f)
                close()
                moveToRelative(1.2f, 4f)
                horizontalLineTo(8.09f)
                lineToRelative(-0.6f, 2f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-3.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                lineTo(15f, 3f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2.03f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.12f)
                lineTo(6f, 13f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(2f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(9f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-9.51f, -6f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.6f, 2f)
                horizontalLineTo(9.89f)
                lineToRelative(0.6f, -2f)
                close()
                moveToRelative(-1.2f, 4f)
                horizontalLineToRelative(5.42f)
                lineToRelative(0.6f, 2f)
                horizontalLineTo(8.69f)
                lineToRelative(0.6f, -2f)
                close()
                moveTo(20f, 20f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(9f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(3.49f)
                lineToRelative(0.6f, -2f)
                horizontalLineToRelative(7.82f)
                lineToRelative(0.6f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _TempleHindu!!
    }

@Suppress("ObjectPropertyName")
private var _TempleHindu: ImageVector? = null

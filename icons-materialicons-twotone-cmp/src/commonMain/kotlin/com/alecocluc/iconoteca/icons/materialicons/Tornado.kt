package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Tornado: ImageVector
    get() {
        if (_Tornado != null) {
            return _Tornado!!
        }
        _Tornado = ImageVector.Builder(
            name = "Tornado",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.1f, 13f)
                horizontalLineToRelative(5.8f)
                lineToRelative(1.74f, -3f)
                horizontalLineTo(7.36f)
                close()
                moveToRelative(2.9f, 5.01f)
                lineTo(13.74f, 15f)
                horizontalLineToRelative(-3.48f)
                close()
                moveTo(4.47f, 5f)
                lineToRelative(1.74f, 3f)
                horizontalLineToRelative(11.58f)
                lineToRelative(1.74f, -3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(1f, 3f)
                lineToRelative(11f, 19f)
                lineTo(23f, 3f)
                horizontalLineTo(1f)
                close()
                moveToRelative(11f, 15.01f)
                lineTo(10.26f, 15f)
                horizontalLineToRelative(3.48f)
                lineTo(12f, 18.01f)
                close()
                moveTo(14.9f, 13f)
                horizontalLineTo(9.1f)
                lineToRelative(-1.74f, -3f)
                horizontalLineToRelative(9.27f)
                lineToRelative(-1.73f, 3f)
                close()
                moveTo(6.21f, 8f)
                lineTo(4.47f, 5f)
                horizontalLineToRelative(15.06f)
                lineToRelative(-1.74f, 3f)
                horizontalLineTo(6.21f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null

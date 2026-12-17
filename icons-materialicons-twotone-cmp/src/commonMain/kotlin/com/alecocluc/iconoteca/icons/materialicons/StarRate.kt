package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.StarRate: ImageVector
    get() {
        if (_StarRate != null) {
            return _StarRate!!
        }
        _StarRate = ImageVector.Builder(
            name = "StarRate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12.94f, 12f)
                lineTo(12f, 8.89f)
                lineTo(11.06f, 12f)
                horizontalLineTo(8.24f)
                lineToRelative(2.27f, 1.62f)
                lineToRelative(-0.93f, 3.01f)
                lineTo(12f, 14.79f)
                lineToRelative(2.42f, 1.84f)
                lineToRelative(-0.93f, -3.01f)
                lineTo(15.76f, 12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 10f)
                horizontalLineToRelative(-7.58f)
                lineTo(12f, 2f)
                lineToRelative(-2.42f, 8f)
                horizontalLineTo(2f)
                lineToRelative(6.17f, 4.41f)
                lineTo(5.83f, 22f)
                lineTo(12f, 17.31f)
                lineTo(18.17f, 22f)
                lineToRelative(-2.35f, -7.59f)
                lineTo(22f, 10f)
                close()
                moveToRelative(-7.58f, 6.63f)
                lineTo(12f, 14.79f)
                lineToRelative(-2.42f, 1.84f)
                lineToRelative(0.93f, -3.01f)
                lineTo(8.24f, 12f)
                horizontalLineToRelative(2.82f)
                lineTo(12f, 8.89f)
                lineToRelative(0.94f, 3.11f)
                horizontalLineToRelative(2.82f)
                lineToRelative(-2.27f, 1.62f)
                lineToRelative(0.93f, 3.01f)
                close()
            }
        }.build()
        return _StarRate!!
    }

@Suppress("ObjectPropertyName")
private var _StarRate: ImageVector? = null

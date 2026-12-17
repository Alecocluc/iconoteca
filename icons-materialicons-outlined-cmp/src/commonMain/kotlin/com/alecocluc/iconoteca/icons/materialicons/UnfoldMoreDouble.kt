package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.UnfoldMoreDouble: ImageVector
    get() {
        if (_UnfoldMoreDouble != null) {
            return _UnfoldMoreDouble!!
        }
        _UnfoldMoreDouble = ImageVector.Builder(
            name = "UnfoldMoreDouble",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.83f)
                lineTo(15.17f, 11f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12f, 5f)
                lineTo(7.41f, 9.59f)
                lineTo(8.83f, 11f)
                lineTo(12f, 7.83f)
                close()
                moveToRelative(0f, -5f)
                lineTo(15.17f, 6f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12f, 0f)
                lineTo(7.41f, 4.59f)
                lineTo(8.83f, 6f)
                lineTo(12f, 2.83f)
                close()
                moveToRelative(0f, 18.34f)
                lineTo(8.83f, 18f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(12f, 24f)
                lineToRelative(4.59f, -4.59f)
                lineTo(15.17f, 18f)
                lineTo(12f, 21.17f)
                close()
                moveToRelative(0f, -5f)
                lineTo(8.83f, 13f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(12f, 19f)
                lineToRelative(4.59f, -4.59f)
                lineTo(15.17f, 13f)
                lineTo(12f, 16.17f)
                close()
            }
        }.build()
        return _UnfoldMoreDouble!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldMoreDouble: ImageVector? = null

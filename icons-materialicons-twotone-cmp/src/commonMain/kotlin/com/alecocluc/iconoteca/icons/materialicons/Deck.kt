package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Deck: ImageVector
    get() {
        if (_Deck != null) {
            return _Deck!!
        }
        _Deck = ImageVector.Builder(
            name = "Deck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4.44f)
                lineTo(8.34f, 7f)
                horizontalLineToRelative(7.32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 9f)
                lineTo(12f, 2f)
                lineTo(2f, 9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineToRelative(9f)
                close()
                moveTo(12f, 4.44f)
                lineTo(15.66f, 7f)
                horizontalLineTo(8.34f)
                lineTo(12f, 4.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.14f, 12f)
                lineToRelative(-1.96f, 0.37f)
                lineToRelative(0.82f, 4.37f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                lineToRelative(0.02f, -4f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineTo(4.9f)
                close()
                moveToRelative(14.96f, 4f)
                horizontalLineTo(15f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1.98f)
                lineToRelative(0.02f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-5.26f)
                lineToRelative(0.82f, -4.37f)
                lineToRelative(-1.96f, -0.37f)
                close()
            }
        }.build()
        return _Deck!!
    }

@Suppress("ObjectPropertyName")
private var _Deck: ImageVector? = null

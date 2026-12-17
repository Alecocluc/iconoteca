package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Airlines: ImageVector
    get() {
        if (_Airlines != null) {
            return _Airlines!!
        }
        _Airlines = ImageVector.Builder(
            name = "Airlines",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14.05f, 6f)
                lineTo(5.8f, 18f)
                horizontalLineToRelative(11.54f)
                lineToRelative(2.25f, -12f)
                horizontalLineToRelative(-5.54f)
                close()
                moveToRelative(0.45f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.34f, 18f)
                horizontalLineTo(5.8f)
                lineToRelative(8.25f, -12f)
                horizontalLineToRelative(5.54f)
                lineToRelative(-2.25f, 12f)
                close()
                moveTo(13f, 4f)
                lineTo(2f, 20f)
                horizontalLineToRelative(17f)
                lineToRelative(3f, -16f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(1.5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _Airlines!!
    }

@Suppress("ObjectPropertyName")
private var _Airlines: ImageVector? = null

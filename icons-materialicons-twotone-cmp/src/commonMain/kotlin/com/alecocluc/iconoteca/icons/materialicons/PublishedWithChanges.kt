package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PublishedWithChanges: ImageVector
    get() {
        if (_PublishedWithChanges != null) {
            return _PublishedWithChanges!!
        }
        _PublishedWithChanges = ImageVector.Builder(
            name = "PublishedWithChanges",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.66f, 9.53f)
                lineToRelative(-7.07f, 7.07f)
                lineToRelative(-4.24f, -4.24f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.83f, 2.83f)
                lineToRelative(5.66f, -5.66f)
                lineToRelative(1.41f, 1.41f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -2.33f, 1.02f, -4.42f, 2.62f, -5.88f)
                lineTo(9f, 8.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3f)
                lineToRelative(2.2f, 2.2f)
                curveTo(3.24f, 6.52f, 2f, 9.11f, 2f, 12f)
                curveToRelative(0f, 5.19f, 3.95f, 9.45f, 9f, 9.95f)
                verticalLineToRelative(-2.02f)
                curveToRelative(-3.94f, -0.49f, -7f, -3.86f, -7f, -7.93f)
                close()
                moveToRelative(18f, 0f)
                curveToRelative(0f, -5.19f, -3.95f, -9.45f, -9f, -9.95f)
                verticalLineToRelative(2.02f)
                curveToRelative(3.94f, 0.49f, 7f, 3.86f, 7f, 7.93f)
                curveToRelative(0f, 2.33f, -1.02f, 4.42f, -2.62f, 5.88f)
                lineTo(15f, 15.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                lineToRelative(-2.2f, -2.2f)
                curveToRelative(1.96f, -1.82f, 3.2f, -4.41f, 3.2f, -7.3f)
                close()
            }
        }.build()
        return _PublishedWithChanges!!
    }

@Suppress("ObjectPropertyName")
private var _PublishedWithChanges: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Send: ImageVector
    get() {
        if (_Send != null) {
            return _Send!!
        }
        _Send = ImageVector.Builder(
            name = "Send",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(4f, 8.25f)
                lineToRelative(7.51f, 1f)
                lineToRelative(-7.5f, -3.22f)
                close()
                moveToRelative(0.01f, 9.72f)
                lineToRelative(7.5f, -3.22f)
                lineToRelative(-7.51f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.01f, 3f)
                lineTo(2f, 10f)
                lineToRelative(15f, 2f)
                lineToRelative(-15f, 2f)
                lineToRelative(0.01f, 7f)
                lineTo(23f, 12f)
                lineTo(2.01f, 3f)
                close()
                moveTo(4f, 8.25f)
                verticalLineTo(6.03f)
                lineToRelative(7.51f, 3.22f)
                lineToRelative(-7.51f, -1f)
                close()
                moveToRelative(0.01f, 9.72f)
                verticalLineToRelative(-2.22f)
                lineToRelative(7.51f, -1f)
                lineToRelative(-7.51f, 3.22f)
                close()
            }
        }.build()
        return _Send!!
    }

@Suppress("ObjectPropertyName")
private var _Send: ImageVector? = null

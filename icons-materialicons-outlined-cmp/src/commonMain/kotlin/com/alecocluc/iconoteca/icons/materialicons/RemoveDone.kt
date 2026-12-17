package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RemoveDone: ImageVector
    get() {
        if (_RemoveDone != null) {
            return _RemoveDone!!
        }
        _RemoveDone = ImageVector.Builder(
            name = "RemoveDone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.84f, 1.98f)
                lineTo(3.43f, 3.39f)
                lineToRelative(10.38f, 10.38f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-4.24f, -4.24f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(5.66f, 5.66f)
                lineToRelative(2.83f, -2.83f)
                lineToRelative(6.6f, 6.6f)
                lineToRelative(1.41f, -1.41f)
                lineTo(4.84f, 1.98f)
                close()
                moveToRelative(13.21f, 10.38f)
                lineTo(23f, 7.4f)
                lineTo(21.57f, 6f)
                lineToRelative(-4.94f, 4.94f)
                lineToRelative(1.42f, 1.42f)
                close()
                moveToRelative(-0.71f, -4.96f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-2.12f, 2.12f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(2.12f, -2.12f)
                close()
                moveTo(1.08f, 12.35f)
                lineToRelative(5.66f, 5.66f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-5.66f, -5.66f)
                lineToRelative(-1.41f, 1.41f)
                close()
            }
        }.build()
        return _RemoveDone!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveDone: ImageVector? = null

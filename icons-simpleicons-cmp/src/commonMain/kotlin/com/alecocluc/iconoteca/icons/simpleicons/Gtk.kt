package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gtk: ImageVector
    get() {
        if (_Gtk != null) {
            return _Gtk!!
        }
        _Gtk = ImageVector.Builder(
            name = "Gtk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.01f, 23.773f)
                verticalLineTo(14.45f)
                lineToRelative(-7.584f, 2.245f)
                close()
                moveToRelative(0f, -13.87f)
                lineTo(0.91f, 3.828f)
                lineToRelative(0.502f, 12.526f)
                lineToRelative(7.597f, -2.249f)
                close()
                moveTo(9.57f, 24f)
                lineToRelative(12.353f, -5.146f)
                lineToRelative(-8.285f, -5.775f)
                lineToRelative(-4.068f, 1.204f)
                close()
                moveTo(23.09f, 5.815f)
                lineToRelative(-9.257f, 2.849f)
                verticalLineToRelative(4.148f)
                lineToRelative(8.237f, 5.741f)
                close()
                moveTo(9.57f, 9.975f)
                verticalLineToRelative(3.964f)
                lineToRelative(3.932f, -1.164f)
                verticalLineToRelative(-4.01f)
                close()
                moveToRelative(-0.228f, -0.52f)
                lineToRelative(4.16f, -1.28f)
                verticalLineTo(0f)
                lineTo(1.231f, 3.37f)
                close()
                moveTo(22.715f, 5.34f)
                lineTo(13.833f, 0.052f)
                verticalLineToRelative(8.021f)
                close()
            }
        }.build()
        return _Gtk!!
    }

@Suppress("ObjectPropertyName")
private var _Gtk: ImageVector? = null

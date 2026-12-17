package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.VirtualReality: ImageVector
    get() {
        if (_VirtualReality != null) {
            return _VirtualReality!!
        }
        _VirtualReality = ImageVector.Builder(
            name = "VirtualReality",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(121.56f, 98.26f)
                lineToRelative(-26f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -11.12f, 0f)
                lineToRelative(-26f, -64f)
                arcToRelative(6f, 6f, 0f, false, true, 11.12f, -4.52f)
                lineTo(90f, 144.06f)
                lineToRelative(20.44f, -50.32f)
                arcToRelative(6f, 6f, 0f, false, true, 11.12f, 4.52f)
                close()
                moveTo(254f, 128f)
                arcToRelative(78.09f, 78.09f, 0f, false, true, -78f, 78f)
                horizontalLineTo(80f)
                arcTo(78f, 78f, 0f, false, true, 80f, 50f)
                horizontalLineToRelative(96f)
                arcTo(78.09f, 78.09f, 0f, false, true, 254f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(66.08f, 66.08f, 0f, false, false, -66f, -66f)
                horizontalLineTo(80f)
                arcToRelative(66f, 66f, 0f, false, false, 0f, 132f)
                horizontalLineToRelative(96f)
                arcTo(66.08f, 66.08f, 0f, false, false, 242f, 128f)
                close()
                moveToRelative(-63.8f, 9.76f)
                lineToRelative(11f, 19.26f)
                arcToRelative(6f, 6f, 0f, false, true, -10.42f, 6f)
                lineToRelative(-12.07f, -21.12f)
                arcTo(27.06f, 27.06f, 0f, false, true, 164f, 142f)
                horizontalLineTo(150f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(20f)
                arcToRelative(26f, 26f, 0f, false, true, 14.2f, 47.76f)
                close()
                moveTo(150f, 130f)
                horizontalLineToRelative(14f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                horizontalLineTo(150f)
                close()
            }
        }.build()
        return _VirtualReality!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualReality: ImageVector? = null

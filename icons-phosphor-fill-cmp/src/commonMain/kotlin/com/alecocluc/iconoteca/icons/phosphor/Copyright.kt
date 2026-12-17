package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Copyright: ImageVector
    get() {
        if (_Copyright != null) {
            return _Copyright!!
        }
        _Copyright = ImageVector.Builder(
            name = "Copyright",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 56f)
                arcToRelative(72f, 72f, 0f, true, false, 72f, 72f)
                arcTo(72.08f, 72.08f, 0f, false, false, 128f, 56f)
                close()
                moveToRelative(0f, 104f)
                arcToRelative(31.8f, 31.8f, 0f, false, false, 25.61f, -12.8f)
                arcToRelative(8f, 8f, 0f, true, true, 12.79f, 9.61f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -57.63f)
                arcToRelative(8f, 8f, 0f, true, true, -12.79f, 9.61f)
                arcTo(32f, 32f, 0f, true, false, 128f, 160f)
                close()
                moveToRelative(0f, -136f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _Copyright!!
    }

@Suppress("ObjectPropertyName")
private var _Copyright: ImageVector? = null

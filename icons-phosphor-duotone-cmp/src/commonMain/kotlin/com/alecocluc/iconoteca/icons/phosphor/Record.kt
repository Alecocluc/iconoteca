package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Record: ImageVector
    get() {
        if (_Record != null) {
            return _Record!!
        }
        _Record = ImageVector.Builder(
            name = "Record",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, -64f, -64f)
                arcTo(64f, 64f, 0f, false, true, 192f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(0f, -160f)
                arcToRelative(72f, 72f, 0f, true, false, 72f, 72f)
                arcTo(72.08f, 72.08f, 0f, false, false, 128f, 56f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, -56f)
                arcTo(56.06f, 56.06f, 0f, false, true, 128f, 184f)
                close()
            }
        }.build()
        return _Record!!
    }

@Suppress("ObjectPropertyName")
private var _Record: ImageVector? = null

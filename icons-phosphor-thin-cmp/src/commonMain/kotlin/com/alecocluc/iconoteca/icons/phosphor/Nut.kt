package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Nut: ImageVector
    get() {
        if (_Nut != null) {
            return _Nut!!
        }
        _Nut = ImageVector.Builder(
            name = "Nut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 84f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 164f)
                close()
                moveToRelative(93.76f, -94.34f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(12f, 12f, 0f, false, false, -11.52f, 0f)
                lineToRelative(-88f, 48.18f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(12f, 12f, 0f, false, false, 6.24f, 10.52f)
                lineToRelative(88f, 48.18f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 11.52f, 0f)
                lineToRelative(88f, -48.18f)
                horizontalLineToRelative(0f)
                arcTo(12f, 12f, 0f, false, false, 228f, 175.82f)
                verticalLineTo(80.18f)
                arcTo(12f, 12f, 0f, false, false, 221.76f, 69.66f)
                close()
                moveTo(220f, 175.82f)
                arcToRelative(4f, 4f, 0f, false, true, -2.08f, 3.5f)
                lineToRelative(-88f, 48.18f)
                arcToRelative(4f, 4f, 0f, false, true, -3.84f, 0f)
                lineToRelative(-88f, -48.17f)
                arcTo(4f, 4f, 0f, false, true, 36f, 175.82f)
                verticalLineTo(80.18f)
                arcToRelative(4f, 4f, 0f, false, true, 2.08f, -3.5f)
                lineToRelative(88f, -48.18f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 3.84f, 0f)
                lineToRelative(88f, 48.18f)
                arcToRelative(4f, 4f, 0f, false, true, 2.08f, 3.5f)
                close()
            }
        }.build()
        return _Nut!!
    }

@Suppress("ObjectPropertyName")
private var _Nut: ImageVector? = null

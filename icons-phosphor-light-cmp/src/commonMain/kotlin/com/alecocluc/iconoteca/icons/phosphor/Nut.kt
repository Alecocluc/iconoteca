package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Nut: ImageVector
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
                moveTo(128f, 82f)
                arcToRelative(46f, 46f, 0f, true, false, 46f, 46f)
                arcTo(46.06f, 46.06f, 0f, false, false, 128f, 82f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 128f, 162f)
                close()
                moveToRelative(94.72f, -94.09f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -13.44f, 0f)
                lineToRelative(-88f, 48.18f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80.18f)
                verticalLineToRelative(95.64f)
                arcToRelative(14f, 14f, 0f, false, false, 7.28f, 12.27f)
                lineToRelative(88f, 48.18f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 13.44f, 0f)
                lineToRelative(88f, -48.18f)
                arcTo(14f, 14f, 0f, false, false, 230f, 175.82f)
                verticalLineTo(80.18f)
                arcTo(14f, 14f, 0f, false, false, 222.72f, 67.91f)
                close()
                moveTo(218f, 175.82f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, 1.75f)
                lineToRelative(-88f, 48.18f)
                arcToRelative(2f, 2f, 0f, false, true, -1.92f, 0f)
                lineTo(39f, 177.57f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, -1.75f)
                verticalLineTo(80.18f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -1.75f)
                lineToRelative(88f, -48.18f)
                arcToRelative(2f, 2f, 0f, false, true, 1.92f, 0f)
                lineToRelative(88f, 48.18f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, 1.75f)
                close()
            }
        }.build()
        return _Nut!!
    }

@Suppress("ObjectPropertyName")
private var _Nut: ImageVector? = null

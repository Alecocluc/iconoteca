package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Antennapod: ImageVector
    get() {
        if (_Antennapod != null) {
            return _Antennapod!!
        }
        _Antennapod = ImageVector.Builder(
            name = "Antennapod",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 7.188f, 10.98f)
                lineToRelative(3.339f, -9.459f)
                arcToRelative(2.118f, 2.118f, 0f, true, true, 2.946f, 0f)
                lineToRelative(3.339f, 9.46f)
                arcTo(12f, 12f, 0f, false, false, 24f, 12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                moveToRelative(0f, 2.824f)
                arcToRelative(9.177f, 9.177f, 0f, false, true, 4.969f, 16.892f)
                lineToRelative(-0.486f, -1.376f)
                arcToRelative(7.765f, 7.765f, 0f, true, false, -8.967f, 0f)
                lineToRelative(-0.485f, 1.376f)
                arcTo(9.177f, 9.177f, 0f, false, true, 12f, 2.824f)
                moveToRelative(0f, 3.529f)
                arcToRelative(5.647f, 5.647f, 0f, false, true, 3.739f, 9.879f)
                lineToRelative(-0.521f, -1.478f)
                arcToRelative(4.235f, 4.235f, 0f, true, false, -6.436f, 0f)
                lineToRelative(-0.522f, 1.478f)
                arcTo(5.647f, 5.647f, 0f, false, true, 12f, 6.353f)
                moveToRelative(0f, 8.298f)
                lineToRelative(-1.618f, 4.584f)
                arcToRelative(7.4f, 7.4f, 0f, false, false, 3.236f, 0f)
                close()
                moveToRelative(-2.21f, 6.258f)
                lineToRelative(-0.937f, 2.656f)
                arcTo(12f, 12f, 0f, false, false, 12f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 3.146f, -0.435f)
                lineToRelative(-0.937f, -2.656f)
                arcToRelative(9.2f, 9.2f, 0f, false, true, -2.209f, 0.267f)
                arcToRelative(9.2f, 9.2f, 0f, false, true, -2.21f, -0.267f)
            }
        }.build()
        return _Antennapod!!
    }

@Suppress("ObjectPropertyName")
private var _Antennapod: ImageVector? = null

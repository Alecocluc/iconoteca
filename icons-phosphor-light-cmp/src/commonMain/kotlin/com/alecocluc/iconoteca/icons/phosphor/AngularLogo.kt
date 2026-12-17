package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AngularLogo: ImageVector
    get() {
        if (_AngularLogo != null) {
            return _AngularLogo!!
        }
        _AngularLogo = ImageVector.Builder(
            name = "AngularLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.31f, 66.46f)
                lineToRelative(-96f, -40f)
                arcToRelative(6.06f, 6.06f, 0f, false, false, -4.62f, 0f)
                lineToRelative(-96f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, -3.64f, 6.33f)
                lineToRelative(16f, 120f)
                arcToRelative(6f, 6f, 0f, false, false, 3.27f, 4.58f)
                lineToRelative(80f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineToRelative(80f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, 3.27f, -4.58f)
                lineToRelative(16f, -120f)
                arcTo(6f, 6f, 0f, false, false, 226.31f, 66.46f)
                close()
                moveToRelative(-23.84f, 121.6f)
                lineTo(128f, 225.29f)
                lineTo(53.53f, 188.06f)
                lineToRelative(-15f, -112.29f)
                lineTo(128f, 38.5f)
                lineToRelative(89.44f, 37.27f)
                close()
                moveToRelative(-79.72f, -103f)
                lineToRelative(-40f, 72f)
                arcToRelative(6f, 6f, 0f, false, false, 10.5f, 5.82f)
                lineTo(104.86f, 142f)
                horizontalLineToRelative(46.28f)
                lineToRelative(11.61f, 20.91f)
                arcTo(6f, 6f, 0f, false, false, 168f, 166f)
                arcToRelative(5.88f, 5.88f, 0f, false, false, 2.9f, -0.76f)
                arcToRelative(6f, 6f, 0f, false, false, 2.34f, -8.15f)
                lineToRelative(-40f, -72f)
                arcToRelative(6f, 6f, 0f, false, false, -10.5f, 0f)
                close()
                moveTo(144.47f, 130f)
                horizontalLineTo(111.53f)
                lineTo(128f, 100.35f)
                close()
            }
        }.build()
        return _AngularLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AngularLogo: ImageVector? = null

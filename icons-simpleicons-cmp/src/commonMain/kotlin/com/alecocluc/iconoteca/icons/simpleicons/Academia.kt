package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Academia: ImageVector
    get() {
        if (_Academia != null) {
            return _Academia!!
        }
        _Academia = ImageVector.Builder(
            name = "Academia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.033f, 21.18f)
                lineTo(13.77f, 0.459f)
                horizontalLineTo(7.869f)
                lineToRelative(1.049f, 2.623f)
                lineTo(1.836f, 21.18f)
                curveTo(1.574f, 22.098f, 0.787f, 22.23f, 0f, 22.361f)
                verticalLineToRelative(1.18f)
                horizontalLineToRelative(6.82f)
                verticalLineToRelative(-1.18f)
                curveTo(4.984f, 22.23f, 3.934f, 21.967f, 4.721f, 20f)
                curveToRelative(0.131f, -0.131f, 0.656f, -1.574f, 1.311f, -3.41f)
                horizontalLineToRelative(8.393f)
                lineToRelative(1.18f, 3.016f)
                curveToRelative(0.131f, 0.525f, 0.262f, 0.918f, 0.262f, 1.311f)
                curveToRelative(0f, 1.049f, -0.918f, 1.443f, -2.623f, 1.443f)
                verticalLineToRelative(1.18f)
                horizontalLineTo(24f)
                verticalLineToRelative(-1.18f)
                curveToRelative(-0.918f, -0.13f, -1.705f, -0.393f, -1.967f, -1.18f)
                close()
                moveTo(6.82f, 14.361f)
                arcToRelative(363.303f, 363.303f, 0f, false, false, 3.279f, -8.525f)
                lineToRelative(3.41f, 8.525f)
                horizontalLineTo(6.82f)
                close()
            }
        }.build()
        return _Academia!!
    }

@Suppress("ObjectPropertyName")
private var _Academia: ImageVector? = null

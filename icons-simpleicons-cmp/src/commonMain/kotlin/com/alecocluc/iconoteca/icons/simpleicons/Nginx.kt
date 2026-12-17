package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nginx: ImageVector
    get() {
        if (_Nginx != null) {
            return _Nginx!!
        }
        _Nginx = ImageVector.Builder(
            name = "Nginx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.605f, 6f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineToRelative(10.395f, -6f)
                verticalLineTo(6f)
                lineTo(12f, 0f)
                close()
                moveToRelative(6f, 16.59f)
                curveToRelative(0f, 0.705f, -0.646f, 1.29f, -1.529f, 1.29f)
                curveToRelative(-0.631f, 0f, -1.351f, -0.255f, -1.801f, -0.81f)
                lineToRelative(-6f, -7.141f)
                verticalLineToRelative(6.66f)
                curveToRelative(0f, 0.721f, -0.57f, 1.29f, -1.274f, 1.29f)
                horizontalLineTo(7.32f)
                curveToRelative(-0.721f, 0f, -1.29f, -0.6f, -1.29f, -1.29f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.705f, 0.63f, -1.29f, 1.5f, -1.29f)
                curveToRelative(0.646f, 0f, 1.38f, 0.255f, 1.83f, 0.81f)
                lineToRelative(5.97f, 7.141f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.721f, 0.6f, -1.29f, 1.29f, -1.29f)
                horizontalLineToRelative(0.075f)
                curveToRelative(0.72f, 0f, 1.29f, 0.6f, 1.29f, 1.29f)
                verticalLineToRelative(9.18f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _Nginx!!
    }

@Suppress("ObjectPropertyName")
private var _Nginx: ImageVector? = null

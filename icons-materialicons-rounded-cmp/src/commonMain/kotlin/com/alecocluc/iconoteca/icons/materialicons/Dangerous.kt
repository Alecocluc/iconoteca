package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Dangerous: ImageVector
    get() {
        if (_Dangerous != null) {
            return _Dangerous!!
        }
        _Dangerous = ImageVector.Builder(
            name = "Dangerous",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.9f, 3f)
                horizontalLineTo(9.1f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.21f, -1.42f, 0.59f)
                lineToRelative(-4.1f, 4.1f)
                curveTo(3.21f, 8.06f, 3f, 8.57f, 3f, 9.1f)
                verticalLineToRelative(5.8f)
                curveToRelative(0f, 0.53f, 0.21f, 1.04f, 0.59f, 1.41f)
                lineToRelative(4.1f, 4.1f)
                curveToRelative(0.37f, 0.38f, 0.88f, 0.59f, 1.41f, 0.59f)
                horizontalLineToRelative(5.8f)
                curveToRelative(0.53f, 0f, 1.04f, -0.21f, 1.41f, -0.59f)
                lineToRelative(4.1f, -4.1f)
                curveToRelative(0.38f, -0.37f, 0.59f, -0.88f, 0.59f, -1.41f)
                verticalLineTo(9.1f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f)
                lineToRelative(-4.1f, -4.1f)
                curveToRelative(-0.37f, -0.38f, -0.88f, -0.59f, -1.41f, -0.59f)
                close()
                moveToRelative(0.64f, 12.54f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineTo(12f, 13.41f)
                lineToRelative(-2.12f, 2.12f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineTo(10.59f, 12f)
                lineTo(8.46f, 9.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineTo(12f, 10.59f)
                lineToRelative(2.12f, -2.12f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineTo(13.41f, 12f)
                lineToRelative(2.12f, 2.12f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.03f, 0.01f, 1.42f)
                close()
            }
        }.build()
        return _Dangerous!!
    }

@Suppress("ObjectPropertyName")
private var _Dangerous: ImageVector? = null

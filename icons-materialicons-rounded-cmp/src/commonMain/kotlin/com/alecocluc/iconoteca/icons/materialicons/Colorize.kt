package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Colorize: ImageVector
    get() {
        if (_Colorize != null) {
            return _Colorize!!
        }
        _Colorize = ImageVector.Builder(
            name = "Colorize",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.71f, 5.63f)
                lineToRelative(-2.34f, -2.34f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-3.12f, 3.12f)
                lineToRelative(-1.23f, -1.21f)
                curveToRelative(-0.39f, -0.39f, -1.02f, -0.38f, -1.41f, 0f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.72f, 0.72f)
                lineToRelative(-8.77f, 8.77f)
                curveToRelative(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f)
                verticalLineToRelative(4.04f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.04f)
                curveToRelative(0.13f, 0f, 0.26f, -0.05f, 0.35f, -0.15f)
                lineToRelative(8.77f, -8.77f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-1.22f, -1.22f)
                lineToRelative(3.12f, -3.12f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, 0.02f, -1.42f)
                close()
                moveTo(6.92f, 19f)
                lineTo(5f, 17.08f)
                lineToRelative(8.06f, -8.06f)
                lineToRelative(1.92f, 1.92f)
                lineTo(6.92f, 19f)
                close()
            }
        }.build()
        return _Colorize!!
    }

@Suppress("ObjectPropertyName")
private var _Colorize: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AutoFitWidth32: ImageVector
    get() {
        if (_AutoFitWidth32 != null) {
            return _AutoFitWidth32!!
        }
        _AutoFitWidth32 = ImageVector.Builder(
            name = "AutoFitWidth32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 6f)
                curveToRelative(0.65f, 0f, 1.18f, 0.5f, 1.24f, 1.12f)
                lineToRelative(0.01f, 0.13f)
                verticalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.12f)
                curveTo(3.08f, 6.5f, 3.6f, 6f, 4.26f, 6f)
                close()
                moveToRelative(23.5f, 0f)
                curveToRelative(0.65f, 0f, 1.18f, 0.5f, 1.24f, 1.12f)
                lineToRelative(0.01f, 0.13f)
                verticalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.12f)
                curveToRelative(0.07f, -0.63f, 0.6f, -1.12f, 1.25f, -1.12f)
                close()
                moveToRelative(-8.63f, 5.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(3.75f, 3.75f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-3.75f, 3.75f)
                lineToRelative(-0.1f, 0.09f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.75f, -1.76f)
                lineToRelative(0.09f, -0.1f)
                lineToRelative(1.61f, -1.61f)
                horizontalLineToRelative(-9.46f)
                lineToRelative(1.61f, 1.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-3.75f, -3.75f)
                lineToRelative(-0.09f, -0.1f)
                curveToRelative(-0.4f, -0.48f, -0.37f, -1.2f, 0.09f, -1.66f)
                lineToRelative(3.75f, -3.75f)
                lineToRelative(0.1f, -0.09f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.75f, 1.76f)
                lineToRelative(-0.09f, 0.1f)
                lineToRelative(-1.61f, 1.61f)
                horizontalLineToRelative(9.46f)
                lineToRelative(-1.61f, -1.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
            }
        }.build()
        return _AutoFitWidth32!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitWidth32: ImageVector? = null

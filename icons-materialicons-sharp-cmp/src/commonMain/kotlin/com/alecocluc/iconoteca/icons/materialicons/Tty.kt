package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Tty: ImageVector
    get() {
        if (_Tty != null) {
            return _Tty!!
        }
        _Tty = ImageVector.Builder(
            name = "Tty",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 15f)
                verticalLineToRelative(6f)
                curveToRelative(-3.28f, 0f, -6.35f, -0.89f, -9f, -2.43f)
                arcTo(17.999f, 17.999f, 0f, false, true, 4.43f, 12f)
                arcTo(17.851f, 17.851f, 0f, false, true, 2f, 3f)
                horizontalLineToRelative(6f)
                lineToRelative(1f, 5f)
                lineToRelative(-2.9f, 2.9f)
                curveToRelative(1.43f, 2.5f, 3.5f, 4.57f, 6f, 6f)
                lineTo(15f, 14f)
                lineToRelative(5f, 1f)
                close()
                moveToRelative(-6f, -9f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-1f, 3f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-2f, -3f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(7f, 1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                close()
                moveToRelative(1f, -3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                close()
                moveToRelative(2f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                close()
                moveToRelative(1f, -3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                close()
                moveToRelative(-8f, 8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-3f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(8f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Tty!!
    }

@Suppress("ObjectPropertyName")
private var _Tty: ImageVector? = null

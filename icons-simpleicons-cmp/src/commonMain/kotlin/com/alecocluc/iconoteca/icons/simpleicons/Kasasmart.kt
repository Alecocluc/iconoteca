package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kasasmart: ImageVector
    get() {
        if (_Kasasmart != null) {
            return _Kasasmart!!
        }
        _Kasasmart = ImageVector.Builder(
            name = "Kasasmart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(-0.5f, 0f, -1f, 0.25f, -1.5f, 0.75f)
                lineTo(7.97f, 3.28f)
                lineToRelative(8.83f, 8.83f)
                curveToRelative(1f, 1f, 1.5f, 2f, 1.5f, 3f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.3f)
                curveToRelative(1.6f, 0f, 2.4f, -0.8f, 2.4f, -2.4f)
                verticalLineToRelative(-8.85f)
                curveToRelative(0f, -1f, -0.5f, -2f, -1.5f, -3f)
                lineToRelative(-9f, -9f)
                curveTo(13f, 0.25f, 12.5f, 0f, 12f, 0f)
                close()
                moveTo(6.9f, 4.34f)
                lineTo(2.89f, 8.37f)
                lineTo(9.6f, 15.1f)
                curveToRelative(1f, 1f, 1.5f, 2f, 1.5f, 3f)
                verticalLineTo(24f)
                horizontalLineToRelative(5.7f)
                verticalLineToRelative(-8.89f)
                curveToRelative(-0.03f, -0.83f, -0.6f, -1.46f, -1.06f, -1.94f)
                lineTo(6.91f, 4.34f)
                close()
                moveToRelative(-5.08f, 5.1f)
                lineToRelative(-0.32f, 0.31f)
                curveToRelative(-1f, 1f, -1.5f, 2f, -1.5f, 3f)
                verticalLineToRelative(8.85f)
                curveTo(0f, 23.2f, 0.8f, 24f, 2.4f, 24f)
                horizontalLineToRelative(7.2f)
                verticalLineToRelative(-5.9f)
                curveToRelative(-0.03f, -0.8f, -0.56f, -1.42f, -1.06f, -1.95f)
                close()
            }
        }.build()
        return _Kasasmart!!
    }

@Suppress("ObjectPropertyName")
private var _Kasasmart: ImageVector? = null

package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Microdotblog: ImageVector
    get() {
        if (_Microdotblog != null) {
            return _Microdotblog!!
        }
        _Microdotblog = ImageVector.Builder(
            name = "Microdotblog",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.4f, 0f, 0f, 4.9f, 0f, 10.95f)
                curveTo(0f, 17f, 5.4f, 21.9f, 12f, 21.9f)
                curveToRelative(1.4f, 0f, 2.85f, -0.25f, 4.2f, -0.7f)
                curveToRelative(0.15f, -0.05f, 0.35f, 0f, 0.45f, 0.1f)
                curveToRelative(1f, 1.35f, 2.55f, 2.3f, 4.25f, 2.7f)
                lineToRelative(0.25f, -0.1f)
                verticalLineToRelative(-0.3f)
                arcToRelative(4.65f, 4.65f, 0f, false, true, 0.2f, -5.9f)
                curveTo(22.9f, 15.85f, 24f, 13.5f, 24f, 10.95f)
                curveTo(24f, 4.9f, 18.55f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.05f, 5.2f)
                curveToRelative(0.15f, 0f, 0.3f, 0.1f, 0.35f, 0.25f)
                lineTo(13.55f, 9f)
                lineToRelative(3.85f, 0.1f)
                curveToRelative(0.15f, 0f, 0.3f, 0.1f, 0.35f, 0.2f)
                curveToRelative(0.05f, 0.15f, 0f, 0.3f, -0.15f, 0.4f)
                lineTo(14.55f, 12f)
                lineToRelative(1.1f, 3.6f)
                curveToRelative(0.05f, 0.15f, 0f, 0.3f, -0.15f, 0.4f)
                horizontalLineToRelative(-0.4f)
                lineToRelative(-3.15f, -2.15f)
                lineTo(8.8f, 16f)
                horizontalLineToRelative(-0.4f)
                curveToRelative(-0.15f, -0.1f, -0.2f, -0.25f, -0.15f, -0.4f)
                lineToRelative(1.1f, -3.6f)
                lineTo(6.3f, 9.7f)
                curveToRelative(-0.15f, -0.1f, -0.2f, -0.25f, -0.15f, -0.4f)
                curveToRelative(0.05f, -0.1f, 0.2f, -0.2f, 0.35f, -0.2f)
                lineToRelative(3.85f, -0.1f)
                lineToRelative(1.25f, -3.55f)
                curveToRelative(0.05f, -0.15f, 0.2f, -0.25f, 0.35f, -0.25f)
                close()
            }
        }.build()
        return _Microdotblog!!
    }

@Suppress("ObjectPropertyName")
private var _Microdotblog: ImageVector? = null

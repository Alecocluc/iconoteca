package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.AlignTop: ImageVector
    get() {
        if (_AlignTop != null) {
            return _AlignTop!!
        }
        _AlignTop = ImageVector.Builder(
            name = "AlignTop",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 15f)
                lineTo(9f, 15f)
                curveTo(9.5523f, 15f, 10f, 14.5523f, 10f, 14f)
                lineTo(10f, 4f)
                curveTo(10f, 3.4477f, 9.5523f, 3f, 9f, 3f)
                lineTo(7f, 3f)
                curveTo(6.4477f, 3f, 6f, 3.4477f, 6f, 4f)
                lineTo(6f, 14f)
                curveTo(6f, 14.5523f, 6.4477f, 15f, 7f, 15f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(13f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(-13f, 0f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-13f)
                close()
            }
        }.build()
        return _AlignTop!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTop: ImageVector? = null

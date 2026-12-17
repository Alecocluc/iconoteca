package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Quickreply: ImageVector
    get() {
        if (_Quickreply != null) {
            return _Quickreply!!
        }
        _Quickreply = ImageVector.Builder(
            name = "Quickreply",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(13.17f)
                lineTo(5.17f, 16f)
                horizontalLineTo(15f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(5f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.17f, 16f)
                lineTo(4f, 17.17f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19f, 23f)
                lineToRelative(3.5f, -7f)
                horizontalLineToRelative(-2.2f)
                lineToRelative(1.7f, -4f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _Quickreply!!
    }

@Suppress("ObjectPropertyName")
private var _Quickreply: ImageVector? = null

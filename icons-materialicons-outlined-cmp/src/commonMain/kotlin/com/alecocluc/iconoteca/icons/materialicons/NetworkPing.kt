package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NetworkPing: ImageVector
    get() {
        if (_NetworkPing != null) {
            return _NetworkPing!!
        }
        _NetworkPing = ImageVector.Builder(
            name = "NetworkPing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 14.67f)
                lineTo(3.41f, 6.09f)
                lineTo(2f, 7.5f)
                lineToRelative(8.5f, 8.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-6.5f)
                lineToRelative(5.15f, -5.15f)
                arcTo(2.5f, 2.5f, 0f, true, false, 19.5f, 6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17f, 8.5f)
                curveToRelative(0f, 0.35f, 0.07f, 0.67f, 0.2f, 0.97f)
                lineToRelative(-5.2f, 5.2f)
                close()
            }
        }.build()
        return _NetworkPing!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkPing: ImageVector? = null

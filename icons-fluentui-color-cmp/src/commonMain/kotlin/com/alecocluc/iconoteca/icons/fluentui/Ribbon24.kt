package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Ribbon24: ImageVector
    get() {
        if (_Ribbon24 != null) {
            return _Ribbon24!!
        }
        _Ribbon24 = ImageVector.Builder(
            name = "Ribbon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(12f, 11.88f), radius = 13.7943f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 13.24f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.61f, -0.68f, 0.97f, -1.18f, 0.62f)
                lineTo(12f, 19.17f)
                lineToRelative(-3.82f, 2.69f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 21.25f)
                verticalLineToRelative(-8f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, 10f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-25.2526f, -47.0004f), radius = 78.1445f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
            }
        }.build()
        return _Ribbon24!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon24: ImageVector? = null

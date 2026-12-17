package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataPie20: ImageVector
    get() {
        if (_DataPie20 != null) {
            return _DataPie20!!
        }
        _DataPie20 = ImageVector.Builder(
            name = "DataPie20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 0.64f to Color(0xFFEA71EF), start = Offset(15.94f, 18f), end = Offset(-6.36f, -4.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 4.07f)
                curveToRelative(0.55f, -0.08f, 1f, 0.38f, 1f, 0.93f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 0.93f, 1f)
                arcTo(7f, 7f, 0f, true, true, 8f, 4.07f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(17.33f, 8.53f), end = Offset(11.6f, 2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.06f, 10f)
                curveToRelative(0.5f, 0f, 0.93f, -0.37f, 0.94f, -0.86f)
                verticalLineTo(9f)
                arcToRelative(7f, 7f, 0f, false, false, -7.14f, -7f)
                curveToRelative(-0.5f, 0.01f, -0.86f, 0.44f, -0.86f, 0.94f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6.06f)
                close()
            }
        }.build()
        return _DataPie20!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie20: ImageVector? = null

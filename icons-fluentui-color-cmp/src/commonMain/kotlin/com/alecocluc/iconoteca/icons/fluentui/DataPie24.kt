package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataPie24: ImageVector
    get() {
        if (_DataPie24 != null) {
            return _DataPie24!!
        }
        _DataPie24 = ImageVector.Builder(
            name = "DataPie24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 0.64f to Color(0xFFEA71EF), start = Offset(19.97f, 22f), end = Offset(-8.78f, -6.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.82f, -0.74f)
                arcToRelative(9f, 9f, 0f, true, false, 9.78f, 9.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, -0.82f)
                horizontalLineTo(11f)
                verticalLineTo(4.78f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(21.2f, 9.76f), end = Offset(14.4f, 2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.73f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.54f, -0.22f)
                arcTo(9f, 9f, 0f, false, true, 22f, 10.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.77f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.2f, 0.08f, -0.4f, 0.23f, -0.53f)
                close()
            }
        }.build()
        return _DataPie24!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie24: ImageVector? = null

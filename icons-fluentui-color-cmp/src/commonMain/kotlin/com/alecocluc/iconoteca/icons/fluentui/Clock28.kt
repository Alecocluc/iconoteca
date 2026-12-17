package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Clock28: ImageVector
    get() {
        if (_Clock28 != null) {
            return _Clock28!!
        }
        _Clock28 = ImageVector.Builder(
            name = "Clock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(6f, 0.67f), end = Offset(18f, 27.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFD1D1FF), start = Offset(13.07f, 8.3f), end = Offset(10.91f, 15.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 7.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(7.1f)
                curveToRelative(0.06f, 0.37f, 0.37f, 0.65f, 0.75f, 0.65f)
                horizontalLineToRelative(5.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(14f)
                verticalLineTo(7.65f)
                close()
            }
        }.build()
        return _Clock28!!
    }

@Suppress("ObjectPropertyName")
private var _Clock28: ImageVector? = null

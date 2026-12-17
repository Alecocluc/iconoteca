package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Shifts24: ImageVector
    get() {
        if (_Shifts24 != null) {
            return _Shifts24!!
        }
        _Shifts24 = ImageVector.Builder(
            name = "Shifts24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(6f, 2f), end = Offset(15f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFDEDEFF), start = Offset(10.91f, 6.56f), end = Offset(8.69f, 13.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(12.5f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Shifts24!!
    }

@Suppress("ObjectPropertyName")
private var _Shifts24: ImageVector? = null

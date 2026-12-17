package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Checkbox24: ImageVector
    get() {
        if (_Checkbox24 != null) {
            return _Checkbox24!!
        }
        _Checkbox24 = ImageVector.Builder(
            name = "Checkbox24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(3.64f, 6.38f), end = Offset(16.07f, 19.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB3E0FF), start = Offset(8.62f, 8.63f), end = Offset(13.47f, 24.31f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(17.28f, 9.28f)
                lineToRelative(-6.75f, 6.75f)
                curveToRelative(-0.3f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                lineToRelative(-2.75f, -2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(10f, 14.44f)
                lineToRelative(6.22f, -6.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _Checkbox24!!
    }

@Suppress("ObjectPropertyName")
private var _Checkbox24: ImageVector? = null

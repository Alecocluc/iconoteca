package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Checkbox20: ImageVector
    get() {
        if (_Checkbox20 != null) {
            return _Checkbox20!!
        }
        _Checkbox20 = ImageVector.Builder(
            name = "Checkbox20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(3.5f, 5.63f), end = Offset(13.16f, 15.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(7.5f)
                curveTo(15.55f, 3f, 17f, 4.46f, 17f, 6.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 13.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB3E0FF), start = Offset(7.54f, 7.46f), end = Offset(11.07f, 18.87f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.85f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(8.5f, 11.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                close()
            }
        }.build()
        return _Checkbox20!!
    }

@Suppress("ObjectPropertyName")
private var _Checkbox20: ImageVector? = null

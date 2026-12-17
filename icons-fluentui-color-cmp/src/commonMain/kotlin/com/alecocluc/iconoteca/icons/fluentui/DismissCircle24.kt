package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DismissCircle24: ImageVector
    get() {
        if (_DismissCircle24 != null) {
            return _DismissCircle24!!
        }
        _DismissCircle24 = ImageVector.Builder(
            name = "DismissCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(5.13f, 3.25f), end = Offset(18.25f, 22.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(8.69f, 12.33f), end = Offset(12.59f, 16.39f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(15.53f, 8.47f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.89f, -0.01f)
                lineToRelative(-0.09f, 0.08f)
                lineTo(12f, 10.94f)
                lineTo(9.53f, 8.47f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.89f, -0.01f)
                lineToRelative(-0.09f, 0.08f)
                lineToRelative(-0.07f, 0.08f)
                curveToRelative(-0.2f, 0.26f, -0.2f, 0.62f, -0.01f, 0.89f)
                lineToRelative(0.08f, 0.09f)
                lineTo(10.94f, 12f)
                lineToRelative(-2.47f, 2.47f)
                lineToRelative(-0.07f, 0.08f)
                curveToRelative(-0.2f, 0.26f, -0.2f, 0.62f, -0.01f, 0.89f)
                lineToRelative(0.08f, 0.09f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.26f, 0.2f, 0.62f, 0.2f, 0.89f, 0.01f)
                lineToRelative(0.09f, -0.08f)
                lineTo(12f, 13.06f)
                lineToRelative(2.47f, 2.47f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.26f, 0.2f, 0.62f, 0.2f, 0.89f, 0.01f)
                lineToRelative(0.09f, -0.08f)
                lineToRelative(0.07f, -0.08f)
                curveToRelative(0.2f, -0.26f, 0.2f, -0.62f, 0.01f, -0.89f)
                lineToRelative(-0.08f, -0.09f)
                lineTo(13.06f, 12f)
                lineToRelative(2.47f, -2.47f)
                lineToRelative(0.07f, -0.08f)
                curveToRelative(0.2f, -0.26f, 0.2f, -0.62f, 0.01f, -0.89f)
                lineToRelative(-0.08f, -0.09f)
                close()
            }
        }.build()
        return _DismissCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle24: ImageVector? = null

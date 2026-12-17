package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatMultiple24: ImageVector
    get() {
        if (_ChatMultiple24 != null) {
            return _ChatMultiple24!!
        }
        _ChatMultiple24 = ImageVector.Builder(
            name = "ChatMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.63f to Color(0xFF3D35B1), 0.85f to Color(0xFF6553C9), 1f to Color(0xFF7660D3), center = Offset(11.03f, 10f), radius = 10.5735f, tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 13.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -4.41f, 6.84f)
                curveToRelative(1.26f, 0.29f, 2.61f, 0.54f, 3.24f, 0.65f)
                arcToRelative(1f, 1f, 0f, false, false, 1.15f, -1.17f)
                arcToRelative(68f, 68f, 0f, false, false, -0.68f, -3.15f)
                curveToRelative(0.45f, -0.96f, 0.7f, -2.04f, 0.7f, -3.17f)
                close()
                moveTo(14.52f, 18f)
                horizontalLineToRelative(-0.04f)
                horizontalLineToRelative(0.04f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 3f), end = Offset(17f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 10.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 4.41f, 6.84f)
                curveToRelative(-1.26f, 0.29f, -2.61f, 0.54f, -3.24f, 0.65f)
                arcToRelative(1f, 1f, 0f, false, true, -1.15f, -1.17f)
                curveToRelative(0.12f, -0.61f, 0.38f, -1.92f, 0.68f, -3.15f)
                arcTo(7.47f, 7.47f, 0f, false, true, 2f, 10.5f)
                close()
                moveTo(9.48f, 15f)
                horizontalLineToRelative(0.04f)
                horizontalLineToRelative(-0.04f)
                close()
            }
        }.build()
        return _ChatMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiple24: ImageVector? = null

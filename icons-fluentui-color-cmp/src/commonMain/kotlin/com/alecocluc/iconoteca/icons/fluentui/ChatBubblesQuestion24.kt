package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatBubblesQuestion24: ImageVector
    get() {
        if (_ChatBubblesQuestion24 != null) {
            return _ChatBubblesQuestion24!!
        }
        _ChatBubblesQuestion24 = ImageVector.Builder(
            name = "ChatBubblesQuestion24",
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
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(7.44f, 6.16f), end = Offset(10f, 15.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.1f, 7.4f)
                curveToRelative(0.25f, -0.5f, 0.6f, -0.86f, 1.04f, -1.1f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, 3f, 0.28f)
                curveToRelative(0.5f, 0.42f, 0.86f, 1.07f, 0.86f, 1.92f)
                curveToRelative(0f, 0.97f, -0.69f, 1.5f, -1.08f, 1.8f)
                lineToRelative(-0.08f, 0.07f)
                curveToRelative(-0.43f, 0.33f, -0.59f, 0.5f, -0.59f, 0.88f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                curveToRelative(0f, -1.13f, 0.71f, -1.7f, 1.16f, -2.06f)
                curveToRelative(0.52f, -0.4f, 0.59f, -0.5f, 0.59f, -0.7f)
                curveToRelative(0f, -0.39f, -0.15f, -0.61f, -0.32f, -0.75f)
                curveToRelative(-0.2f, -0.16f, -0.46f, -0.24f, -0.68f, -0.24f)
                curveToRelative(-0.3f, 0f, -0.5f, 0.05f, -0.65f, 0.13f)
                curveToRelative(-0.14f, 0.08f, -0.3f, 0.21f, -0.44f, 0.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.32f, -0.71f)
                close()
                moveTo(9.5f, 13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _ChatBubblesQuestion24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatBubblesQuestion24: ImageVector? = null

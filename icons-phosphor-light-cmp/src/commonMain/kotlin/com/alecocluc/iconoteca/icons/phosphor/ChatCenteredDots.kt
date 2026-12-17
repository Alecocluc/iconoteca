package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatCenteredDots: ImageVector
    get() {
        if (_ChatCenteredDots != null) {
            return _ChatCenteredDots!!
        }
        _ChatCenteredDots = ImageVector.Builder(
            name = "ChatCenteredDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(99.47f)
                arcToRelative(2f, 2f, 0f, false, true, 1.71f, 1f)
                lineToRelative(0f, 0f)
                lineTo(116f, 223.2f)
                arcToRelative(14f, 14f, 0f, false, false, 24f, 0.05f)
                lineTo(154.82f, 199f)
                arcToRelative(2f, 2f, 0f, false, true, 1.71f, -1f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 142f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(156.53f)
                arcToRelative(14f, 14f, 0f, false, false, -12f, 6.75f)
                lineTo(129.72f, 217f)
                arcToRelative(2f, 2f, 0f, false, true, -3.46f, 0f)
                lineToRelative(-14.8f, -24.22f)
                arcToRelative(14.09f, 14.09f, 0f, false, false, -12f, -6.77f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-80f, -64f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 120f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 94f, 120f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 182f, 120f)
                close()
            }
        }.build()
        return _ChatCenteredDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCenteredDots: ImageVector? = null

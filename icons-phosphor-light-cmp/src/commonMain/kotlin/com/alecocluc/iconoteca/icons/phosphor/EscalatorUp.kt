package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EscalatorUp: ImageVector
    get() {
        if (_EscalatorUp != null) {
            return _EscalatorUp!!
        }
        _EscalatorUp = ImageVector.Builder(
            name = "EscalatorUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 42f)
                horizontalLineTo(171.5f)
                arcToRelative(14f, 14f, 0f, false, false, -10.28f, 4.5f)
                lineTo(70f, 145.36f)
                arcToRelative(2f, 2f, 0f, false, true, -1.47f, 0.64f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(84.5f)
                arcToRelative(14f, 14f, 0f, false, false, 10.28f, -4.5f)
                lineTo(186f, 110.64f)
                arcToRelative(2f, 2f, 0f, false, true, 1.47f, -0.64f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 224f, 42f)
                close()
                moveToRelative(2f, 54f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(187.5f)
                arcToRelative(14f, 14f, 0f, false, false, -10.28f, 4.5f)
                lineTo(86f, 201.36f)
                arcToRelative(2f, 2f, 0f, false, true, -1.47f, 0.64f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(160f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(68.5f)
                arcToRelative(14f, 14f, 0f, false, false, 10.28f, -4.5f)
                lineTo(170f, 54.64f)
                arcTo(2f, 2f, 0f, false, true, 171.5f, 54f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(2.24f, 75.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(206f, 166.49f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(166.49f)
                lineToRelative(-13.76f, 13.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(24f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                close()
            }
        }.build()
        return _EscalatorUp!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorUp: ImageVector? = null

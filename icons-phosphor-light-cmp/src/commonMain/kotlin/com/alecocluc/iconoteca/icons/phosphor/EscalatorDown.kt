package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EscalatorDown: ImageVector
    get() {
        if (_EscalatorDown != null) {
            return _EscalatorDown!!
        }
        _EscalatorDown = ImageVector.Builder(
            name = "EscalatorDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171.76f, 84.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(194f, 89.51f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(89.51f)
                lineToRelative(13.76f, -13.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                close()
                moveTo(238f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(171.5f)
                arcToRelative(14f, 14f, 0f, false, true, -10.29f, -4.51f)
                lineTo(70f, 110.64f)
                arcTo(2f, 2f, 0f, false, false, 68.5f, 110f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, true, 18f, 96f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 32f, 42f)
                horizontalLineTo(84.5f)
                arcToRelative(14f, 14f, 0f, false, true, 10.29f, 4.51f)
                lineTo(186f, 145.36f)
                arcToRelative(2f, 2f, 0f, false, false, 1.47f, 0.64f)
                horizontalLineTo(224f)
                arcTo(14f, 14f, 0f, false, true, 238f, 160f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(187.5f)
                arcToRelative(14f, 14f, 0f, false, true, -10.29f, -4.51f)
                lineTo(86f, 54.64f)
                arcTo(2f, 2f, 0f, false, false, 84.5f, 54f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(68.5f)
                arcToRelative(14f, 14f, 0f, false, true, 10.29f, 4.51f)
                lineTo(170f, 201.36f)
                arcToRelative(2f, 2f, 0f, false, false, 1.47f, 0.64f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _EscalatorDown!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorDown: ImageVector? = null

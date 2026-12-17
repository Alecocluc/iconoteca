package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EscalatorDown: ImageVector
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
                moveTo(167.51f, 88.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(188f, 75f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(75f)
                lineToRelative(3.51f, -3.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                close()
                moveTo(244f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(171.5f)
                arcToRelative(20.08f, 20.08f, 0f, false, true, -14.7f, -6.44f)
                lineTo(66.75f, 116f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, true, 12f, 96f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 32f, 36f)
                horizontalLineTo(84.5f)
                arcToRelative(20.08f, 20.08f, 0f, false, true, 14.7f, 6.44f)
                lineTo(189.25f, 140f)
                horizontalLineTo(224f)
                arcTo(20f, 20f, 0f, false, true, 244f, 160f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(187.5f)
                arcToRelative(20.08f, 20.08f, 0f, false, true, -14.7f, -6.44f)
                lineTo(82.75f, 60f)
                horizontalLineTo(36f)
                verticalLineTo(92f)
                horizontalLineTo(68.5f)
                arcToRelative(20.08f, 20.08f, 0f, false, true, 14.7f, 6.44f)
                lineTo(173.25f, 196f)
                horizontalLineTo(220f)
                close()
            }
        }.build()
        return _EscalatorDown!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorDown: ImageVector? = null

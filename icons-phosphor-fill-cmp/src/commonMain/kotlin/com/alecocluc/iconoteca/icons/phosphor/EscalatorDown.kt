package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.EscalatorDown: ImageVector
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
                moveTo(170.34f, 85.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(192f, 84.69f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(84.69f)
                lineToRelative(10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveTo(224f, 144f)
                horizontalLineTo(187.5f)
                lineTo(96.26f, 45.15f)
                arcTo(16.06f, 16.06f, 0f, false, false, 84.5f, 40f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 56f)
                verticalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(68.5f)
                lineToRelative(91.24f, 98.85f)
                arcTo(16.06f, 16.06f, 0f, false, false, 171.5f, 216f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(160f)
                arcTo(16f, 16f, 0f, false, false, 224f, 144f)
                close()
            }
        }.build()
        return _EscalatorDown!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorDown: ImageVector? = null

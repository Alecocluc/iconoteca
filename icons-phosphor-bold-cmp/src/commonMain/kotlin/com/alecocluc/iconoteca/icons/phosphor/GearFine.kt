package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GearFine: ImageVector
    get() {
        if (_GearFine != null) {
            return _GearFine!!
        }
        _GearFine = ImageVector.Builder(
            name = "GearFine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 116f)
                horizontalLineTo(219.22f)
                arcTo(91.1f, 91.1f, 0f, false, false, 213f, 92.79f)
                lineToRelative(11.08f, -6.4f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -20.78f)
                lineTo(201f, 72f)
                arcToRelative(92.85f, 92.85f, 0f, false, false, -17f, -17f)
                lineToRelative(6.41f, -11.11f)
                arcToRelative(12f, 12f, 0f, true, false, -20.78f, -12f)
                lineTo(163.21f, 43f)
                arcTo(91.1f, 91.1f, 0f, false, false, 140f, 36.78f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(36.78f)
                arcTo(91.1f, 91.1f, 0f, false, false, 92.79f, 43f)
                lineToRelative(-6.4f, -11.08f)
                arcToRelative(12f, 12f, 0f, false, false, -20.78f, 12f)
                lineTo(72f, 55f)
                arcTo(92.85f, 92.85f, 0f, false, false, 55f, 72f)
                lineTo(43.93f, 65.61f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 20.78f)
                lineTo(43f, 92.79f)
                arcTo(91.1f, 91.1f, 0f, false, false, 36.78f, 116f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(36.78f)
                arcTo(91.1f, 91.1f, 0f, false, false, 43f, 163.21f)
                lineToRelative(-11.08f, 6.4f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 20.78f)
                lineTo(55f, 184f)
                arcToRelative(92.85f, 92.85f, 0f, false, false, 17f, 17f)
                lineToRelative(-6.41f, 11.11f)
                arcToRelative(12f, 12f, 0f, true, false, 20.78f, 12f)
                lineTo(92.79f, 213f)
                arcTo(91.1f, 91.1f, 0f, false, false, 116f, 219.22f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(219.22f)
                arcTo(91.1f, 91.1f, 0f, false, false, 163.21f, 213f)
                lineToRelative(6.4f, 11.08f)
                arcToRelative(12f, 12f, 0f, false, false, 20.78f, -12f)
                lineTo(184f, 201f)
                arcToRelative(92.85f, 92.85f, 0f, false, false, 17f, -17f)
                lineToRelative(11.11f, 6.41f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, -20.78f)
                lineTo(213f, 163.21f)
                arcTo(91.1f, 91.1f, 0f, false, false, 219.22f, 140f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(128f, 60f)
                arcToRelative(68.1f, 68.1f, 0f, false, true, 66.92f, 56f)
                horizontalLineToRelative(-60f)
                lineToRelative(-30f, -52f)
                arcTo(67.61f, 67.61f, 0f, false, true, 128f, 60f)
                close()
                moveTo(60f, 128f)
                arcTo(67.9f, 67.9f, 0f, false, true, 84.16f, 76.07f)
                lineToRelative(30f, 51.93f)
                lineToRelative(-30f, 51.93f)
                arcTo(67.9f, 67.9f, 0f, false, true, 60f, 128f)
                close()
                moveToRelative(68f, 68f)
                arcToRelative(67.61f, 67.61f, 0f, false, true, -23.07f, -4f)
                lineToRelative(30f, -52f)
                horizontalLineToRelative(60f)
                arcTo(68.1f, 68.1f, 0f, false, true, 128f, 196f)
                close()
            }
        }.build()
        return _GearFine!!
    }

@Suppress("ObjectPropertyName")
private var _GearFine: ImageVector? = null

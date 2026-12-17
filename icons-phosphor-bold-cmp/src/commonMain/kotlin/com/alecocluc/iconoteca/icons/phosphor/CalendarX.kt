package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CalendarX: ImageVector
    get() {
        if (_CalendarX != null) {
            return _CalendarX!!
        }
        _CalendarX = ImageVector.Builder(
            name = "CalendarX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160.49f, 136.49f)
                lineTo(145f, 152f)
                lineToRelative(15.52f, 15.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 169f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(111f, 152f)
                lineTo(95.51f, 136.49f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(128f, 135f)
                lineToRelative(15.51f, -15.52f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                close()
                moveTo(228f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 48f, 28f)
                horizontalLineTo(68f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(72f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(20f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveTo(52f, 52f)
                verticalLineTo(76f)
                horizontalLineTo(204f)
                verticalLineTo(52f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                horizontalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(204f, 204f)
                verticalLineTo(100f)
                horizontalLineTo(52f)
                verticalLineTo(204f)
                close()
            }
        }.build()
        return _CalendarX!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarX: ImageVector? = null

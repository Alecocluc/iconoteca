package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CalendarCheck: ImageVector
    get() {
        if (_CalendarCheck != null) {
            return _CalendarCheck!!
        }
        _CalendarCheck = ImageVector.Builder(
            name = "CalendarCheck",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(188f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveTo(68f, 52f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                horizontalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                horizontalLineToRelative(16f)
                verticalLineTo(76f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(100f)
                horizontalLineTo(204f)
                verticalLineTo(204f)
                close()
                moveToRelative(120.49f, -84.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 159f)
                lineToRelative(39.51f, -39.52f)
                arcTo(12f, 12f, 0f, false, true, 172.49f, 119.51f)
                close()
            }
        }.build()
        return _CalendarCheck!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheck: ImageVector? = null

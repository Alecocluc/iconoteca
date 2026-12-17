package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartLineUp: ImageVector
    get() {
        if (_ChartLineUp != null) {
            return _ChartLineUp!!
        }
        _ChartLineUp = ImageVector.Builder(
            name = "ChartLineUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(99f)
                lineToRelative(43.51f, -43.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineTo(128f, 127f)
                lineToRelative(43f, -43f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(101f)
                lineToRelative(-51.51f, 51.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(96f, 129f)
                lineTo(44f, 181f)
                verticalLineToRelative(15f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 208f)
                close()
            }
        }.build()
        return _ChartLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineUp: ImageVector? = null

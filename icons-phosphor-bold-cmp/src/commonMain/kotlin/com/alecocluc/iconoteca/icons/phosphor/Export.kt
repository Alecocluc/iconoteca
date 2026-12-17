package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Export: ImageVector
    get() {
        if (_Export != null) {
            return _Export!!
        }
        _Export = ImageVector.Builder(
            name = "Export",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 112f)
                verticalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(112f)
                arcTo(20f, 20f, 0f, false, true, 56f, 92f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(60f)
                verticalLineToRelative(88f)
                horizontalLineTo(196f)
                verticalLineTo(116f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(24f)
                arcTo(20f, 20f, 0f, false, true, 220f, 112f)
                close()
                moveTo(96.49f, 72.49f)
                lineTo(116f, 53f)
                verticalLineToRelative(83f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(53f)
                lineToRelative(19.51f, 19.52f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                lineToRelative(-40f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                close()
            }
        }.build()
        return _Export!!
    }

@Suppress("ObjectPropertyName")
private var _Export: ImageVector? = null

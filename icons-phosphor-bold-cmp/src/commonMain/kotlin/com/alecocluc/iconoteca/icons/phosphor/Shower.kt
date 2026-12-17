package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Shower: ImageVector
    get() {
        if (_Shower != null) {
            return _Shower!!
        }
        _Shower = ImageVector.Builder(
            name = "Shower",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 236f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 68f, 236f)
                close()
                moveToRelative(16f, -48f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 84f, 188f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 20f, 188f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 52f, 188f)
                close()
                moveTo(256f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(221f)
                lineTo(195.19f, 77.79f)
                lineTo(173.74f, 203.33f)
                arcToRelative(20f, 20f, 0f, false, true, -33.86f, 10.8f)
                lineToRelative(-98f, -98f)
                arcTo(20f, 20f, 0f, false, true, 52.72f, 82.25f)
                lineToRelative(125.5f, -21.44f)
                lineToRelative(26.95f, -26.95f)
                arcTo(19.86f, 19.86f, 0f, false, true, 219.31f, 28f)
                horizontalLineTo(244f)
                arcTo(12f, 12f, 0f, false, true, 256f, 40f)
                close()
                moveTo(169.32f, 86.68f)
                lineToRelative(-105f, 17.94f)
                lineToRelative(87.07f, 87.07f)
                close()
            }
        }.build()
        return _Shower!!
    }

@Suppress("ObjectPropertyName")
private var _Shower: ImageVector? = null

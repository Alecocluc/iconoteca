package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AsteriskSimple: ImageVector
    get() {
        if (_AsteriskSimple != null) {
            return _AsteriskSimple!!
        }
        _AsteriskSimple = ImageVector.Builder(
            name = "AsteriskSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(59.15f, 87.35f)
                lineTo(141f, 131.12f)
                lineToRelative(33.13f, 39.76f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, 10.24f)
                lineTo(128f, 140.5f)
                lineTo(94.15f, 181.12f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, -10.24f)
                lineTo(115f, 131.12f)
                lineTo(68.85f, 111.35f)
                arcToRelative(8f, 8f, 0f, true, true, 6.3f, -14.7f)
                lineTo(120f, 115.87f)
                verticalLineTo(70f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(45.87f)
                lineToRelative(44.85f, -19.22f)
                arcToRelative(8f, 8f, 0f, true, true, 6.3f, 14.7f)
                close()
            }
        }.build()
        return _AsteriskSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AsteriskSimple: ImageVector? = null

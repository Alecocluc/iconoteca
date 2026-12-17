package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SkipForwardCircle: ImageVector
    get() {
        if (_SkipForwardCircle != null) {
            return _SkipForwardCircle!!
        }
        _SkipForwardCircle = ImageVector.Builder(
            name = "SkipForwardCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96f, 96f, 0f, false, false, 128f, 32f)
                close()
                moveTo(96f, 168f)
                verticalLineTo(88f)
                lineToRelative(64f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(25.57f)
                lineTo(100.24f, 81.22f)
                arcTo(8f, 8f, 0f, false, false, 88f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 12.24f, 6.78f)
                lineTo(152f, 142.43f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 160f, 80f)
                close()
                moveToRelative(-56f, 73.57f)
                verticalLineTo(102.43f)
                lineTo(144.91f, 128f)
                close()
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _SkipForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardCircle: ImageVector? = null

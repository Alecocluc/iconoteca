package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SkipBackCircle: ImageVector
    get() {
        if (_SkipBackCircle != null) {
            return _SkipBackCircle!!
        }
        _SkipBackCircle = ImageVector.Builder(
            name = "SkipBackCircle",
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
                moveToRelative(32f, 136f)
                lineTo(96f, 128f)
                lineToRelative(64f, -40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveTo(163.88f, 81f)
                arcToRelative(8f, 8f, 0f, false, false, -8.12f, 0.22f)
                lineTo(104f, 113.57f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(142.43f)
                lineToRelative(51.76f, 32.35f)
                arcTo(8f, 8f, 0f, false, false, 168f, 168f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 163.88f, 81f)
                close()
                moveTo(152f, 153.57f)
                lineTo(111.09f, 128f)
                lineTo(152f, 102.43f)
                close()
            }
        }.build()
        return _SkipBackCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBackCircle: ImageVector? = null

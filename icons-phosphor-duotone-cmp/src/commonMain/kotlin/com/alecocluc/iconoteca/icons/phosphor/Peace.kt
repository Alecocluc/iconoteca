package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Peace: ImageVector
    get() {
        if (_Peace != null) {
            return _Peace!!
        }
        _Peace = ImageVector.Builder(
            name = "Peace",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(88f, 104f)
                arcToRelative(87.48f, 87.48f, 0f, false, true, -11.64f, 43.7f)
                lineTo(136f, 123.84f)
                verticalLineTo(40.37f)
                arcTo(88.11f, 88.11f, 0f, false, true, 216f, 128f)
                close()
                moveTo(120f, 40.37f)
                verticalLineToRelative(83.47f)
                lineTo(51.64f, 171.7f)
                arcTo(88f, 88f, 0f, false, true, 120f, 40.37f)
                close()
                moveTo(60.84f, 184.79f)
                lineTo(120f, 143.37f)
                verticalLineToRelative(72.26f)
                arcTo(87.85f, 87.85f, 0f, false, true, 60.84f, 184.79f)
                close()
                moveTo(136f, 215.63f)
                verticalLineTo(143.37f)
                lineToRelative(59.16f, 41.42f)
                arcTo(87.85f, 87.85f, 0f, false, true, 136f, 215.63f)
                close()
            }
        }.build()
        return _Peace!!
    }

@Suppress("ObjectPropertyName")
private var _Peace: ImageVector? = null

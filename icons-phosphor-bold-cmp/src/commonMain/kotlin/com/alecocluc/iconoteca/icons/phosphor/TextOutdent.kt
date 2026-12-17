package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextOutdent: ImageVector
    get() {
        if (_TextOutdent != null) {
            return _TextOutdent!!
        }
        _TextOutdent = ImageVector.Builder(
            name = "TextOutdent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(96f)
                arcTo(12f, 12f, 0f, false, true, 228f, 128f)
                close()
                moveTo(120f, 76f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(96f, 104f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(72f, 148f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -20.49f)
                lineTo(49f, 96f)
                lineTo(80.49f, 64.48f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-40f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(40f, 40f)
                arcTo(12f, 12f, 0f, false, false, 72f, 148f)
                close()
            }
        }.build()
        return _TextOutdent!!
    }

@Suppress("ObjectPropertyName")
private var _TextOutdent: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatLinesUp: ImageVector
    get() {
        if (_ArrowFatLinesUp != null) {
            return _ArrowFatLinesUp!!
        }
        _ArrowFatLinesUp = ImageVector.Builder(
            name = "ArrowFatLinesUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 111.51f)
                lineToRelative(-96f, -96f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(12f, 12f, 0f, false, false, 32f, 132f)
                horizontalLineTo(68f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -20.49f)
                close()
                moveTo(176f, 108f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(61f)
                lineToRelative(67f, -67f)
                lineToRelative(67f, 67f)
                close()
                moveToRelative(12f, 108f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(96f)
                arcTo(12f, 12f, 0f, false, true, 188f, 216f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(96f)
                arcTo(12f, 12f, 0f, false, true, 188f, 176f)
                close()
            }
        }.build()
        return _ArrowFatLinesUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesUp: ImageVector? = null

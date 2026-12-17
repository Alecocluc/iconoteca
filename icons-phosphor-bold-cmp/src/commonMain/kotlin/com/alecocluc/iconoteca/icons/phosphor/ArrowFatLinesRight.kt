package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatLinesRight: ImageVector
    get() {
        if (_ArrowFatLinesRight != null) {
            return _ArrowFatLinesRight!!
        }
        _ArrowFatLinesRight = ImageVector.Builder(
            name = "ArrowFatLinesRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 119.51f)
                lineToRelative(-96f, -96f)
                arcTo(12f, 12f, 0f, false, false, 124f, 32f)
                verticalLineTo(68f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 20.49f, 8.49f)
                lineToRelative(96f, -96f)
                arcTo(12f, 12f, 0f, false, false, 240.49f, 119.51f)
                close()
                moveTo(148f, 195f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(92f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(61f)
                lineToRelative(67f, 67f)
                close()
                moveTo(52f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(40f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLinesRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesRight: ImageVector? = null

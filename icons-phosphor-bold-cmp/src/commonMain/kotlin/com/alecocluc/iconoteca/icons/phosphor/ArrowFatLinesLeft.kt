package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatLinesLeft: ImageVector
    get() {
        if (_ArrowFatLinesLeft != null) {
            return _ArrowFatLinesLeft!!
        }
        _ArrowFatLinesLeft = ImageVector.Builder(
            name = "ArrowFatLinesLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 68f)
                horizontalLineToRelative(-4f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -20.49f, -8.49f)
                lineToRelative(-96f, 96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(96f, 96f)
                arcTo(12f, 12f, 0f, false, false, 132f, 224f)
                verticalLineTo(188f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 136f, 68f)
                close()
                moveToRelative(-12f, 96f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(19f)
                lineTo(41f, 128f)
                lineToRelative(67f, -67f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(4f)
                close()
                moveTo(228f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-40f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLinesLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesLeft: ImageVector? = null

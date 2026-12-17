package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LinkSimpleBreak: ImageVector
    get() {
        if (_LinkSimpleBreak != null) {
            return _LinkSimpleBreak!!
        }
        _LinkSimpleBreak = ImageVector.Builder(
            name = "LinkSimpleBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(209.94f, 113.94f)
                lineToRelative(-96f, 96f)
                arcToRelative(48f, 48f, 0f, false, true, -67.88f, -67.88f)
                lineToRelative(96f, -96f)
                arcToRelative(48f, 48f, 0f, false, true, 67.88f, 67.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 80f)
                arcToRelative(55.67f, 55.67f, 0f, false, true, -16.4f, 39.6f)
                lineToRelative(-30.07f, 30.06f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, -11.32f)
                lineToRelative(30.07f, -30.06f)
                arcToRelative(40f, 40f, 0f, true, false, -56.57f, -56.56f)
                lineTo(117.66f, 81.77f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(136.4f, 40.4f)
                arcTo(56f, 56f, 0f, false, true, 232f, 80f)
                close()
                moveToRelative(-93.66f, 94.22f)
                lineToRelative(-30.06f, 30.06f)
                arcToRelative(40f, 40f, 0f, true, true, -56.56f, -56.57f)
                lineToRelative(30.05f, -30.05f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(40.4f, 136.4f)
                arcToRelative(56f, 56f, 0f, false, false, 79.2f, 79.2f)
                lineToRelative(30.06f, -30.07f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.31f)
                close()
            }
        }.build()
        return _LinkSimpleBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleBreak: ImageVector? = null

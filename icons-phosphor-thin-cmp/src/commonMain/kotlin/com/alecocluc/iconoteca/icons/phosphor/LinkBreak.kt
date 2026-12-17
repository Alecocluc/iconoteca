package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LinkBreak: ImageVector
    get() {
        if (_LinkBreak != null) {
            return _LinkBreak!!
        }
        _LinkBreak = ImageVector.Builder(
            name = "LinkBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(193.46f, 62.54f)
                arcToRelative(36.06f, 36.06f, 0f, false, false, -50.92f, 0f)
                lineTo(130.89f, 74.76f)
                arcToRelative(4f, 4f, 0f, false, true, -5.78f, -5.52f)
                lineTo(136.82f, 57f)
                arcToRelative(44f, 44f, 0f, true, true, 62.29f, 62.15f)
                lineToRelative(-12.35f, 11.78f)
                arcToRelative(4f, 4f, 0f, true, true, -5.52f, -5.78f)
                lineToRelative(12.28f, -11.72f)
                arcTo(36f, 36f, 0f, false, false, 193.46f, 62.54f)
                close()
                moveToRelative(-68.35f, 118.7f)
                lineToRelative(-11.65f, 12.22f)
                arcToRelative(36f, 36f, 0f, false, true, -51f, -50.85f)
                lineToRelative(12.28f, -11.72f)
                arcToRelative(4f, 4f, 0f, false, false, -5.52f, -5.78f)
                lineTo(56.89f, 136.89f)
                arcTo(44f, 44f, 0f, true, false, 119.18f, 199f)
                lineToRelative(11.71f, -12.28f)
                arcToRelative(4f, 4f, 0f, true, false, -5.78f, -5.52f)
                close()
                moveTo(208f, 156f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(48f, 100f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(112f, 80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(184f)
                arcTo(4f, 4f, 0f, false, false, 160f, 180f)
                close()
                moveTo(96f, 76f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, false, 96f, 76f)
                close()
            }
        }.build()
        return _LinkBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkBreak: ImageVector? = null

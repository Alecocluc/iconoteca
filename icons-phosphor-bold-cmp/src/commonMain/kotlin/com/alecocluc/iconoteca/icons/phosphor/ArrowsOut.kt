package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsOut: ImageVector
    get() {
        if (_ArrowsOut != null) {
            return _ArrowsOut!!
        }
        _ArrowsOut = ImageVector.Builder(
            name = "ArrowsOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 48f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(77f)
                lineToRelative(-35.51f, 35.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(179f, 60f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(48f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveTo(95.51f, 143.51f)
                lineTo(60f, 179f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(77f)
                lineToRelative(35.52f, -35.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
                moveTo(208f, 148f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(19f)
                lineToRelative(-35.51f, -35.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(179f, 196f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(160f)
                arcTo(12f, 12f, 0f, false, false, 208f, 148f)
                close()
                moveTo(77f, 60f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(77f)
                lineToRelative(35.51f, 35.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
        }.build()
        return _ArrowsOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOut: ImageVector? = null

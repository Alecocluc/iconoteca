package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaperPlaneRight: ImageVector
    get() {
        if (_PaperPlaneRight != null) {
            return _PaperPlaneRight!!
        }
        _PaperPlaneRight = ImageVector.Builder(
            name = "PaperPlaneRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.89f, 117.43f)
                lineToRelative(-168f, -95.88f)
                arcTo(12f, 12f, 0f, false, false, 36.7f, 36f)
                lineToRelative(31.05f, 90.48f)
                verticalLineToRelative(0.05f)
                arcToRelative(4.09f, 4.09f, 0f, false, true, 0f, 2.74f)
                lineTo(36.72f, 220f)
                arcTo(12f, 12f, 0f, false, false, 48f, 236f)
                arcToRelative(12.13f, 12.13f, 0f, false, false, 5.93f, -1.57f)
                lineToRelative(167.94f, -96.08f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -20.92f)
                close()
                moveToRelative(-4f, 14f)
                lineTo(50f, 227.47f)
                arcToRelative(4f, 4f, 0f, false, true, -5.7f, -4.88f)
                lineToRelative(31f, -90.59f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(75.35f)
                arcToRelative(0.65f, 0.65f, 0f, false, true, 0f, -0.13f)
                lineTo(44.25f, 33.37f)
                arcTo(4f, 4f, 0f, false, true, 50f, 28.52f)
                lineToRelative(168f, 95.87f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 7f)
                close()
            }
        }.build()
        return _PaperPlaneRight!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneRight: ImageVector? = null

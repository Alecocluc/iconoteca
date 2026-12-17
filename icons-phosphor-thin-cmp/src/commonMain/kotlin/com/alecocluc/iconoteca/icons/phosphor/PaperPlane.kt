package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaperPlane: ImageVector
    get() {
        if (_PaperPlane != null) {
            return _PaperPlane!!
        }
        _PaperPlane = ImageVector.Builder(
            name = "PaperPlane",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.43f, 202.08f)
                lineTo(138.35f, 34.14f)
                arcToRelative(12f, 12f, 0f, false, false, -20.92f, 0f)
                lineToRelative(-95.88f, 168f)
                arcTo(12f, 12f, 0f, false, false, 32f, 220f)
                arcToRelative(12f, 12f, 0f, false, false, 4f, -0.7f)
                lineToRelative(90.48f, -31.05f)
                horizontalLineToRelative(0.05f)
                arcToRelative(4.09f, 4.09f, 0f, false, true, 2.74f, 0f)
                lineToRelative(90.66f, 31f)
                arcToRelative(12f, 12f, 0f, false, false, 14.49f, -17.2f)
                close()
                moveTo(227f, 210.56f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, -4.45f, 1.17f)
                lineToRelative(-90.59f, -31f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(60.65f)
                lineToRelative(-0.13f, 0f)
                lineToRelative(-90.5f, 31.06f)
                arcToRelative(4f, 4f, 0f, false, true, -4.85f, -5.7f)
                lineToRelative(95.87f, -168f)
                arcToRelative(4f, 4f, 0f, false, true, 7f, 0f)
                lineToRelative(96.08f, 168f)
                arcTo(3.89f, 3.89f, 0f, false, true, 227f, 210.56f)
                close()
            }
        }.build()
        return _PaperPlane!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlane: ImageVector? = null

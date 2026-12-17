package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaperPlane: ImageVector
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
                moveTo(241.42f, 198.2f)
                lineToRelative(-0.06f, -0.09f)
                lineTo(145.3f, 30.17f)
                arcToRelative(20f, 20f, 0f, false, false, -34.82f, 0f)
                lineTo(14.58f, 198.2f)
                arcToRelative(20f, 20f, 0f, false, false, 24.1f, 28.64f)
                lineToRelative(89.2f, -30.61f)
                lineToRelative(89.45f, 30.61f)
                arcToRelative(20.22f, 20.22f, 0f, false, false, 6.72f, 1.16f)
                arcToRelative(20f, 20f, 0f, false, false, 17.37f, -29.8f)
                close()
                moveTo(140f, 175f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(54.93f)
                lineTo(40.76f, 200.75f)
                lineTo(127.89f, 48.06f)
                lineToRelative(87.34f, 152.7f)
                close()
            }
        }.build()
        return _PaperPlane!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlane: ImageVector? = null

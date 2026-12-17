package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Intersect: ImageVector
    get() {
        if (_Intersect != null) {
            return _Intersect!!
        }
        _Intersect = ImageVector.Builder(
            name = "Intersect",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174.63f, 81.37f)
                arcToRelative(80f, 80f, 0f, true, false, -93.26f, 93.26f)
                arcToRelative(80f, 80f, 0f, true, false, 93.26f, -93.26f)
                close()
                moveTo(100.69f, 136f)
                lineTo(120f, 155.31f)
                arcTo(63.48f, 63.48f, 0f, false, true, 96f, 160f)
                arcTo(63.48f, 63.48f, 0f, false, true, 100.69f, 136f)
                close()
                moveToRelative(33.75f, 11.13f)
                lineToRelative(-25.57f, -25.57f)
                arcToRelative(64.65f, 64.65f, 0f, false, true, 12.69f, -12.69f)
                lineToRelative(25.57f, 25.57f)
                arcTo(64.65f, 64.65f, 0f, false, true, 134.44f, 147.13f)
                close()
                moveTo(155.31f, 120f)
                lineTo(136f, 100.69f)
                arcTo(63.48f, 63.48f, 0f, false, true, 160f, 96f)
                arcTo(63.48f, 63.48f, 0f, false, true, 155.31f, 120f)
                close()
                moveTo(32f, 96f)
                arcToRelative(64f, 64f, 0f, false, true, 126f, -16f)
                arcTo(80.08f, 80.08f, 0f, false, false, 80.05f, 158f)
                arcTo(64.11f, 64.11f, 0f, false, true, 32f, 96f)
                close()
                moveTo(160f, 224f)
                arcTo(64.11f, 64.11f, 0f, false, true, 98f, 176f)
                arcTo(80.08f, 80.08f, 0f, false, false, 176f, 98f)
                arcTo(64f, 64f, 0f, false, true, 160f, 224f)
                close()
            }
        }.build()
        return _Intersect!!
    }

@Suppress("ObjectPropertyName")
private var _Intersect: ImageVector? = null

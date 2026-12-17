package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Club: ImageVector
    get() {
        if (_Club != null) {
            return _Club!!
        }
        _Club = ImageVector.Builder(
            name = "Club",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 90f)
                quadToRelative(-2.59f, 0f, -5.16f, 0.24f)
                arcToRelative(54f, 54f, 0f, true, false, -101.69f, 0f)
                curveTo(75.45f, 90.08f, 73.73f, 90f, 72f, 90f)
                arcTo(54f, 54f, 0f, true, false, 99.85f, 190.28f)
                lineToRelative(-9.6f, 32f)
                arcTo(6f, 6f, 0f, false, false, 96f, 230f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 5.75f, -7.72f)
                lineToRelative(-9.6f, -32f)
                arcTo(54f, 54f, 0f, true, false, 184f, 90f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(41.92f, 41.92f, 0f, false, true, -35.06f, -18.87f)
                arcToRelative(6f, 6f, 0f, false, false, -10.76f, 5f)
                lineTo(151.94f, 218f)
                horizontalLineTo(104.06f)
                lineToRelative(13.76f, -45.84f)
                arcToRelative(6f, 6f, 0f, false, false, -10.76f, -5f)
                arcToRelative(42f, 42f, 0f, true, true, -20.91f, -62.69f)
                arcToRelative(6f, 6f, 0f, false, false, 7f, -9f)
                arcToRelative(42f, 42f, 0f, true, true, 69.72f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 7f, 9f)
                arcTo(42f, 42f, 0f, true, true, 184f, 186f)
                close()
            }
        }.build()
        return _Club!!
    }

@Suppress("ObjectPropertyName")
private var _Club: ImageVector? = null

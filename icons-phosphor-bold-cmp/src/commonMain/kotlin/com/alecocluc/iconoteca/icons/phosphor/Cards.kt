package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cards: ImageVector
    get() {
        if (_Cards != null) {
            return _Cards!!
        }
        _Cards = ImageVector.Builder(
            name = "Cards",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 72f)
                horizontalLineTo(36f)
                arcTo(20f, 20f, 0f, false, false, 16f, 92f)
                verticalLineTo(204f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(180f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(92f)
                arcTo(20f, 20f, 0f, false, false, 180f, 72f)
                close()
                moveToRelative(-4f, 128f)
                horizontalLineTo(40f)
                verticalLineTo(96f)
                horizontalLineTo(176f)
                close()
                moveTo(240f, 52f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(220f)
                arcTo(20f, 20f, 0f, false, true, 240f, 52f)
                close()
            }
        }.build()
        return _Cards!!
    }

@Suppress("ObjectPropertyName")
private var _Cards: ImageVector? = null

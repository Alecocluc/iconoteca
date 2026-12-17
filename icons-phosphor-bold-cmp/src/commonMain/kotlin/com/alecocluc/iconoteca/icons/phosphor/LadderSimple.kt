package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LadderSimple: ImageVector
    get() {
        if (_LadderSimple != null) {
            return _LadderSimple!!
        }
        _LadderSimple = ImageVector.Builder(
            name = "LadderSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 20f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(60f)
                horizontalLineTo(76f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(196f)
                horizontalLineTo(180f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 192f, 20f)
                close()
                moveTo(180f, 84f)
                verticalLineToRelative(32f)
                horizontalLineTo(76f)
                verticalLineTo(84f)
                close()
                moveTo(76f, 172f)
                verticalLineTo(140f)
                horizontalLineTo(180f)
                verticalLineToRelative(32f)
                close()
            }
        }.build()
        return _LadderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LadderSimple: ImageVector? = null

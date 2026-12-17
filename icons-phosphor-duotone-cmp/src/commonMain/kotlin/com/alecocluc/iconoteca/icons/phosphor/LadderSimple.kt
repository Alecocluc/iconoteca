package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LadderSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 32f)
                verticalLineTo(224f)
                horizontalLineTo(64f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(64f)
                horizontalLineTo(72f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192f)
                horizontalLineTo(184f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 192f, 24f)
                close()
                moveToRelative(-8f, 56f)
                verticalLineToRelative(40f)
                horizontalLineTo(72f)
                verticalLineTo(80f)
                close()
                moveTo(72f, 176f)
                verticalLineTo(136f)
                horizontalLineTo(184f)
                verticalLineToRelative(40f)
                close()
            }
        }.build()
        return _LadderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LadderSimple: ImageVector? = null

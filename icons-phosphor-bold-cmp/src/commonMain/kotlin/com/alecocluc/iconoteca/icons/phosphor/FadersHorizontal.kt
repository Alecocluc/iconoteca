package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FadersHorizontal: ImageVector
    get() {
        if (_FadersHorizontal != null) {
            return _FadersHorizontal!!
        }
        _FadersHorizontal = ImageVector.Builder(
            name = "FadersHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 80f)
                arcTo(12f, 12f, 0f, false, true, 40f, 68f)
                horizontalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 28f, 80f)
                close()
                moveToRelative(188f, 84f)
                horizontalLineTo(184f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-84f, 0f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-24f, -48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(92f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(120f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(48f)
                arcTo(12f, 12f, 0f, false, false, 108f, 116f)
                close()
            }
        }.build()
        return _FadersHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _FadersHorizontal: ImageVector? = null
